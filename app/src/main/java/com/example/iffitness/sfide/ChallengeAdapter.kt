package com.example.iffitness.sfide

import android.os.Build
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.annotation.RequiresApi
import androidx.recyclerview.widget.RecyclerView
import com.example.iffitness.R

class ChallengeAdapter(
    private val challenges: List<Challenge_class>
) : RecyclerView.Adapter<ChallengeAdapter.ChallengeViewHolder>() {

    class ChallengeViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val challengeName: TextView = view.findViewById(R.id.challengeName)
        val challengeDays: TextView = view.findViewById(R.id.challengeDays)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ChallengeViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.challenges_item_challenge, parent, false)
        return ChallengeViewHolder(view)
    }

    @RequiresApi(Build.VERSION_CODES.O)
    override fun onBindViewHolder(holder: ChallengeViewHolder, position: Int) {
        val challenge = challenges[position]
        holder.challengeName.text = challenge.nome
        holder.challengeDays.text = "Giorni rimanenti: ${challenge.giorniRimanenti()}"

        // Find the correct index in the global list
        val globalIndex = ChallengesGlobal.getChallenges().indexOf(challenge)

        // Add click listener for challenge details
        holder.itemView.setOnClickListener {
            val fragment = ChallengeDetailsFragment()
            val args = Bundle()
            args.putInt("challengeIndex", globalIndex) // Pass the correct global index
            fragment.arguments = args

            (holder.itemView.context as? androidx.fragment.app.FragmentActivity)?.supportFragmentManager?.beginTransaction()
                ?.replace(R.id.fragment_container, fragment)
                ?.addToBackStack(null)
                ?.commit()
        }
    }

    override fun getItemCount(): Int = challenges.size
}