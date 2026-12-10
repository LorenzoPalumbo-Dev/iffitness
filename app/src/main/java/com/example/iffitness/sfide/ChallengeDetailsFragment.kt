package com.example.iffitness.sfide

import android.os.Bundle
import android.app.AlertDialog
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ProgressBar
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.iffitness.R
import com.example.iffitness.UserManager
import com.example.iffitness.SportManager
import com.google.android.material.snackbar.Snackbar

class ChallengeDetailsFragment : Fragment() {

    class ChallengeViewModel : ViewModel() {
        var progressiAccumulati: MutableMap<Int, Int> = mutableMapOf()
        var progressiUtenti: MutableMap<Int, MutableMap<UserManager.User, Int>> = mutableMapOf()
    }

    private lateinit var challengeViewModel: ChallengeViewModel
    private var parametroExtraTotale: Int = 0
    private var challengeIndex: Int = -1

    private fun updateProgressBar(view: View) {
        val circularProgressBar = view.findViewById<ProgressBar>(R.id.circularProgressBar)
        val progressTextCenter = view.findViewById<TextView>(R.id.progressTextCenter)

        val progressiAccumulati = challengeViewModel.progressiAccumulati[challengeIndex] ?: 0
        val progressPercentage = if (parametroExtraTotale > 0) {
            (progressiAccumulati * 100) / parametroExtraTotale
        } else {
            0
        }

        circularProgressBar.progress = progressPercentage
        progressTextCenter.text = String.format("%d / %d", progressiAccumulati, parametroExtraTotale)
    }

    private fun updateRanking() {
        val challenge = ChallengesGlobal.getChallenges()[challengeIndex]
        val rankingRecyclerView: RecyclerView = requireView().findViewById(R.id.rankingRecyclerView)

        val progressiUtenti = challengeViewModel.progressiUtenti[challengeIndex] ?: mutableMapOf()

        val ranking = challenge.partecipanti.map { user ->
            val progress = progressiUtenti[user] ?: 0
            user to progress
        }.sortedByDescending { it.second }

        rankingRecyclerView.adapter = RankingAdapter(ranking)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        challengeIndex = arguments?.getInt("challengeIndex") ?: -1
        val challenge = ChallengesGlobal.getChallenges()[challengeIndex]

        if (challengeIndex != -1) {
            parametroExtraTotale = challenge.parametroExtra
            challengeViewModel.progressiAccumulati.putIfAbsent(challengeIndex, 0)

            // Imposta i dati nei TextView
            view.findViewById<TextView>(R.id.textViewChallengeName).text = "${challenge.nome}"
            view.findViewById<TextView>(R.id.textViewChallengeDate).text =
                "Data inizio sfida: ${challenge.dataOdierna}"
            view.findViewById<TextView>(R.id.textViewChallengeDateEnd).text =
                "Data fine sfida: ${challenge.dataSelezionata}"
            view.findViewById<TextView>(R.id.textViewChallengeSport).text =
                "Sport: ${challenge.sport}"
            view.findViewById<TextView>(R.id.textViewChallengeActivity).text =
                "Attività: ${challenge.attivita}"

            val challengeExtraTextView = view.findViewById<TextView>(R.id.textViewChallengeExtra)
            val imageViewChallenge = view.findViewById<ImageView>(R.id.imageViewChallenge)

            // Dynamic update based on SportManager metrics and image
            val sportDetails = SportManager.sports[challenge.sport]
            if (sportDetails != null) {
                val firstActivity = sportDetails.activities.firstOrNull()
                val firstMetric = sportDetails.metrics[firstActivity]?.firstOrNull()
                val metrica = challenge.metrica

                challengeExtraTextView.text = if (firstMetric != null) {
                    "Obiettivo rimanente: ${parametroExtraTotale} ${metrica}"
                } else {
                    "Obiettivo specifico: ${parametroExtraTotale}"
                }

                // Set the image for the selected sport
                imageViewChallenge.setImageResource(sportDetails.imageResId)
            } else {
                challengeExtraTextView.text = "Dettagli non disponibili per questo sport."
                imageViewChallenge.setImageDrawable(null) // Clear the image if sport is not found
            }

            val participantsTextView = view.findViewById<TextView>(R.id.textViewChallengeParticipants)

            // Funzione per aggiornare il numero di partecipanti
            fun updateParticipantsCount() {
                val participantsCount = challenge.partecipanti.size
                participantsTextView.text = "Partecipanti: $participantsCount"
            }

            // Imposta il numero iniziale di partecipanti
            updateParticipantsCount()

            val participants = challenge.partecipanti
            val recyclerView: RecyclerView = view.findViewById(R.id.participantsRecyclerView)
            recyclerView.layoutManager = GridLayoutManager(requireContext(), 3)
            recyclerView.adapter = ParticipantAdapter(participants)

            val addPartecipanteLayout = view.findViewById<LinearLayout>(R.id.addPartecipanteLayout)

            addPartecipanteLayout.setOnClickListener {
                val currentUser = UserManager.currentUser
                val friends = currentUser?.friends ?: emptyList()
                val users: MutableList<UserManager.User> = friends.mapNotNull { username ->
                    val user = UserManager.getUser(username)
                    // Escludi chi è già partecipante
                    if (user != null && challenge.partecipanti.none { it.username == user.username }) user else null
                }.toMutableList()

                if (users.isEmpty()) {
                    Snackbar.make(view, "Hai già aggiunto tutti gli amici disponibili!", Snackbar.LENGTH_SHORT).show()
                    return@setOnClickListener
                }

                val dialogView = LayoutInflater.from(requireContext()).inflate(R.layout.challenges_dialog_user_list, null)
                val userList = dialogView.findViewById<RecyclerView>(R.id.userList)

                userList.layoutManager = LinearLayoutManager(requireContext())
                userList.adapter = UserAdapter(users, emptyList()) { user ->
                    if (challenge.partecipanti == null) {
                        challenge.partecipanti = mutableListOf()
                    }
                    challenge.partecipanti.add(user)
                    // Aggiungi la challenge anche all'utente
                    if (user.challenges == null) user.challenges = mutableListOf()
                    if (!user.challenges!!.contains(challenge)) {
                        user.challenges!!.add(challenge)
                    }
                    recyclerView.adapter?.notifyDataSetChanged()
                    updateParticipantsCount()
                    updateRanking()
                    Snackbar.make(view, "${user.username} aggiunto alla sfida!", Snackbar.LENGTH_SHORT).show()
                }

                AlertDialog.Builder(requireContext())
                    .setTitle("Aggiungi Partecipanti")
                    .setView(dialogView)
                    .setNegativeButton("Chiudi", null)
                    .show()
            }
            updateProgressBar(view)

            val rankingRecyclerView: RecyclerView = view.findViewById(R.id.rankingRecyclerView)
            rankingRecyclerView.layoutManager = LinearLayoutManager(requireContext())

            val ranking = challenge.partecipanti.map { user ->
                val progress = challengeViewModel.progressiAccumulati[challengeIndex] ?: 0
                user to progress
            }.sortedByDescending { it.second }

            rankingRecyclerView.adapter = RankingAdapter(ranking)

            updateProgressBar(view)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        challengeViewModel = ViewModelProvider(requireActivity())[ChallengeViewModel::class.java]

        val view = inflater.inflate(R.layout.challenges_fragment_challenge_details, container, false)

        val btnRegisterActivity = view.findViewById<Button>(R.id.btnRegisterActivity)

        btnRegisterActivity.setOnClickListener {
            val input = EditText(requireContext())
            input.hint = "Inserisci i progressi"

            AlertDialog.Builder(requireContext())
                .setTitle("Registra attività")
                .setView(input)
                .setPositiveButton("Conferma") { _, _ ->
                    val inputText = input.text.toString()
                    if (inputText.isEmpty() || !inputText.matches(Regex("\\d+"))) {
                        Snackbar.make(view, "Inserisci un valore numerico valido!", Snackbar.LENGTH_SHORT).show()
                        return@setPositiveButton
                    }

                    val progressi = inputText.toInt()
                    val progressiAccumulati = challengeViewModel.progressiAccumulati[challengeIndex] ?: 0
                    val nuoviProgressi = progressiAccumulati + progressi

                    if (nuoviProgressi >= parametroExtraTotale) {
                        challengeViewModel.progressiAccumulati[challengeIndex] = parametroExtraTotale
                        Snackbar.make(view, "Sfida completata! Ottimo lavoro!", Snackbar.LENGTH_LONG).show()
                    } else {
                        challengeViewModel.progressiAccumulati[challengeIndex] = nuoviProgressi
                        Snackbar.make(view, "Hai registrato $progressi progressi. Continua così!", Snackbar.LENGTH_SHORT).show()
                    }

                    val progressiUtenti = challengeViewModel.progressiUtenti.getOrPut(challengeIndex) { mutableMapOf() }
                    val currentUser = UserManager.currentUser

                    if (currentUser != null) {
                        val nuoviProgressi = (progressiUtenti[currentUser] ?: 0) + progressi
                        progressiUtenti[currentUser] = nuoviProgressi
                    }

                    // Aggiorna la dicitura
                    val progressiAggiornati = challengeViewModel.progressiAccumulati[challengeIndex] ?: 0
                    val challengeExtraTextView = view.findViewById<TextView>(R.id.textViewChallengeExtra)
                    val sportDetails = SportManager.sports[ChallengesGlobal.getChallenges()[challengeIndex].sport]
                    val challenge = ChallengesGlobal.getChallenges()[challengeIndex]
                    if (sportDetails != null) {
                        val firstActivity = sportDetails.activities.firstOrNull()
                        val firstMetric = sportDetails.metrics[firstActivity]?.firstOrNull()

                        challengeExtraTextView.text = if (firstMetric != null) {
                            "Obiettivo: ${parametroExtraTotale - progressiAggiornati} ${challenge.metrica}"
                        } else {
                            "Obiettivo specifico: ${parametroExtraTotale - progressiAggiornati}"
                        }
                    }

                    updateProgressBar(view)

                    updateRanking()
                }
                .setNegativeButton("Annulla", null)
                .show()
        }

        return view
    }
}