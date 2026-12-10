package com.example.iffitness.sfide

import android.app.AlertDialog
import android.app.DatePickerDialog
import android.os.Build
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.annotation.RequiresApi
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.iffitness.R
import com.example.iffitness.SportManager
import com.example.iffitness.UserManager
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.*

class ChallengesFragment : Fragment() {

    private lateinit var sportsAdapter: SportsAdapter
    private var sports: List<String> = listOf()
    private var challengesBySport: Map<String, List<Challenge_class>> = mapOf()
    private var filteredSports: List<String> = listOf()

    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val rootView = inflater.inflate(R.layout.challenges_fragment_challenges, container, false)

        val sportsRecyclerView: RecyclerView = rootView.findViewById(R.id.sportsRecyclerView)

        sports = SportManager.sports.keys.toList()
        challengesBySport = sports.associateWith { sport ->
            ChallengesGlobal.getChallenges().filter { it.sport == sport }
        }
        filteredSports = sports.filter { sport ->
            challengesBySport[sport]?.isNotEmpty() == true
        }

        sportsAdapter = SportsAdapter(filteredSports, challengesBySport)
        sportsRecyclerView.layoutManager = LinearLayoutManager(requireContext())
        sportsRecyclerView.adapter = sportsAdapter

        val addChallengeButton = rootView.findViewById<View>(R.id.AddChallenge)
        addChallengeButton.setOnClickListener {
            showAddChallengeDialog()
        }

        return rootView
    }

    @RequiresApi(Build.VERSION_CODES.O)
    private fun showAddChallengeDialog() {
        val dialogView = LayoutInflater.from(requireContext()).inflate(R.layout.challenges_dialog_add_challenge, null)

        val challengeNameInput = dialogView.findViewById<EditText>(R.id.ChallengeTitleInput)
        val sportSpinner = dialogView.findViewById<Spinner>(R.id.ChallengeSportSpinner)
        val activitySpinner = dialogView.findViewById<Spinner>(R.id.ChallengeActivitySpinner)
        val targetInput = dialogView.findViewById<EditText>(R.id.ChallengeTargetInput)
        val metricSpinner = dialogView.findViewById<Spinner>(R.id.extraInput)
        val datePickerLayout = dialogView.findViewById<LinearLayout>(R.id.selectDateLayout)
        val selectedDateText = dialogView.findViewById<TextView>(R.id.selectedDateText)
        var selectedDate: String? = null

        // Popola spinner sport
        val sportsList = SportManager.sports.keys.toList()
        val sportAdapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_dropdown_item, sportsList)
        sportSpinner.adapter = sportAdapter

        // Popola spinner attività e metriche in base allo sport selezionato
        sportSpinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>, view: View?, position: Int, id: Long) {
                val selectedSport = sportsList[position]
                val activities = SportManager.sports[selectedSport]?.activities ?: emptyList()
                val activityAdapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_dropdown_item, activities)
                activitySpinner.adapter = activityAdapter

                val metrics = if (activities.isNotEmpty()) {
                    SportManager.sports[selectedSport]?.metrics?.get(activities[0]) ?: emptyList()
                } else emptyList()
                val metricAdapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_dropdown_item, metrics)
                metricSpinner.adapter = metricAdapter
            }
            override fun onNothingSelected(parent: AdapterView<*>) {}
        }

        activitySpinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>, view: View?, position: Int, id: Long) {
                val selectedSport = sportSpinner.selectedItem.toString()
                val selectedActivity = activitySpinner.selectedItem?.toString() ?: ""
                val metrics = SportManager.sports[selectedSport]?.metrics?.get(selectedActivity) ?: emptyList()
                val metricAdapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_dropdown_item, metrics)
                metricSpinner.adapter = metricAdapter
            }
            override fun onNothingSelected(parent: AdapterView<*>) {}
        }

        // Gestione selezione data
        datePickerLayout?.setOnClickListener {
            val calendar = Calendar.getInstance()
            val year = calendar.get(Calendar.YEAR)
            val month = calendar.get(Calendar.MONTH)
            val day = calendar.get(Calendar.DAY_OF_MONTH)

            val datePicker = DatePickerDialog(requireContext(), { _, selectedYear, selectedMonth, selectedDay ->
                selectedDate = "$selectedDay/${selectedMonth + 1}/$selectedYear"
                selectedDateText.text = "Data selezionata: $selectedDate"
            }, year, month, day)

            calendar.set(year, month, day)
            datePicker.datePicker.minDate = calendar.timeInMillis
            datePicker.show()
        }

        AlertDialog.Builder(requireContext())
            .setTitle("Crea una nuova sfida")
            .setView(dialogView)
            .setPositiveButton("Conferma") { _, _ ->
                val challengeName = challengeNameInput.text.toString()
                val sport = sportSpinner.selectedItem?.toString() ?: ""
                val activity = activitySpinner.selectedItem?.toString() ?: ""
                val target = targetInput.text.toString().toIntOrNull() ?: 0
                val metric = metricSpinner.selectedItem?.toString() ?: ""

                if (challengeName.isNotEmpty() && sport.isNotEmpty() && selectedDate != null) {
                    val utenteCreatore = UserManager.currentUser
                    if (utenteCreatore != null) {
                        val newChallenge = Challenge_class(
                            nome = challengeName,
                            dataOdierna = LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")),
                            dataSelezionata = selectedDate!!,
                            sport = sport,
                            attivita = activity,
                            parametroExtra = target,
                            metrica = metric,
                            partecipanti = mutableListOf(utenteCreatore)
                        )
                        ChallengesGlobal.addChallenge(newChallenge)
                        // Aggiorna i dati e la lista
                        challengesBySport = sports.associateWith { sport ->
                            ChallengesGlobal.getChallenges().filter { it.sport == sport }
                        }
                        filteredSports = sports.filter { sport ->
                            challengesBySport[sport]?.isNotEmpty() == true
                        }
                        sportsAdapter = SportsAdapter(filteredSports, challengesBySport)
                        view?.findViewById<RecyclerView>(R.id.sportsRecyclerView)?.adapter = sportsAdapter
                    }
                }
            }
            .setNegativeButton("Annulla", null)
            .show()
    }
}