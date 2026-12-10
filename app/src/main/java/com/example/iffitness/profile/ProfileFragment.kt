package com.example.iffitness.profile

import android.os.Bundle
import android.text.SpannableString
import android.text.style.UnderlineSpan
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.viewpager2.widget.ViewPager2
import com.example.iffitness.R
import com.example.iffitness.UserManager
import com.example.iffitness.profile.friends.FriendPageFragment
import kotlin.text.replace

class ProfileFragment : Fragment() {

    private var utente1 = UserManager.Companion.getUser("admin")

    private lateinit var viewPager: ViewPager2
    private lateinit var btnAttivita: Button
    private lateinit var btnInfo: Button
    private lateinit var usernameTextView: TextView
    private lateinit var nomeTextView: TextView
    private lateinit var paeseTextView: TextView
    private lateinit var numAmiciTextView: TextView
    private lateinit var numAttivitaTextView: TextView
    private lateinit var desctizioneProfiloTextView: TextView
    private lateinit var userIconImageView: ImageView

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        return inflater.inflate(R.layout.profile_fragment_profile, container, false)

    }


    private fun underlineText(text: String): CharSequence {
        return SpannableString(text).apply {
            setSpan(UnderlineSpan(), 0, text.length, 0)
        }
    }

    private fun updateButtonStyles(activeIndex: Int) {
        if (activeIndex == 0) {
            btnAttivita.text = underlineText("I MIEI POST")
            btnInfo.text = "INFO PERSONALI"
        } else {
            btnAttivita.text = "I MIEI POST"
            btnInfo.text = underlineText("INFO PERSONALI")
        }
    }


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)


        viewPager = view.findViewById(R.id.viewPager)
        btnAttivita = view.findViewById(R.id.activityBtn)
        btnInfo = view.findViewById(R.id.infoBtn)
        usernameTextView = view.findViewById(R.id.tv_username)
        nomeTextView = view.findViewById(R.id.tv_nome)
        paeseTextView = view.findViewById(R.id.tv_nazione)
        numAmiciTextView = view.findViewById(R.id.tv_n_amici)
        numAttivitaTextView = view.findViewById(R.id.tv_n_attivita)
        desctizioneProfiloTextView = view.findViewById(R.id.profileDescription)
        userIconImageView = view.findViewById(R.id.userIconProfile)


        val userIconName = utente1?.userIcon ?: "ic_account"
        val userIconId = resources.getIdentifier(userIconName, "drawable", requireContext().packageName)
        if (userIconId != 0) {
            userIconImageView.setImageResource(userIconId)
        } else {
            userIconImageView.setImageResource(R.drawable.ic_account) // fallback image
        }
        usernameTextView.text = "${utente1?.username ?: 0}"
        nomeTextView.text = "${utente1?.nome ?: "Nome\nsconosciuto"}"
        paeseTextView.text = "${utente1?.nazione ?: 0}"
        numAmiciTextView.text = "${utente1?.friends?.size ?: 0} amici"
        numAttivitaTextView.text = "${utente1?.postList?.size ?: 0} post"
        desctizioneProfiloTextView.text = "${utente1?.descrizione ?: "Nessuna descrizione disponibile"}"

        viewPager.adapter = ProfilePagerAdapter(this)

        // 3️⃣ Stile iniziale
        updateButtonStyles(0)

        // 4️⃣ Listener click
        btnAttivita.setOnClickListener {
            viewPager.currentItem = 0
            updateButtonStyles(0)
        }

        btnInfo.setOnClickListener {
            viewPager.currentItem = 1
            updateButtonStyles(1)
        }

        // 5️⃣ Swipe handler
        viewPager.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                updateButtonStyles(position)
            }
        })

        numAmiciTextView.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, FriendPageFragment())
                .addToBackStack(null)
                .commit()
        }
    }





}