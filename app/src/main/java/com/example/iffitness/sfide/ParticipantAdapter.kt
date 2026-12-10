package com.example.iffitness.sfide

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.iffitness.R
import com.example.iffitness.UserManager
import kotlin.collections.get

class ParticipantAdapter(private val participants: List<UserManager.User>) :
    RecyclerView.Adapter<ParticipantAdapter.ParticipantViewHolder>() {

    class ParticipantViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val profilePic: ImageView = view.findViewById(R.id.profilePic)
        val username: TextView = view.findViewById(R.id.username)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ParticipantViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.challenges_item_partecipant, parent, false)
        return ParticipantViewHolder(view)
    }


    override fun onBindViewHolder(holder: ParticipantViewHolder, position: Int) {
        val participant = participants[position]

        // Mostra l'immagine personalizzata se presente, altrimenti quella di default
        if (!participant.userIcon.isNullOrEmpty() && participant.userIcon!!.startsWith("http")) {
            Thread {
                try {
                    val url = java.net.URL(participant.userIcon)
                    val bitmap = android.graphics.BitmapFactory.decodeStream(url.openConnection().getInputStream())
                    holder.profilePic.post {
                        holder.profilePic.setImageBitmap(bitmap)
                    }
                } catch (e: Exception) {
                    e.printStackTrace()
                    holder.profilePic.post {
                        holder.profilePic.setImageResource(R.drawable.img_nunu_pic)
                    }
                }
            }.start()
        } else if (!participant.userIcon.isNullOrEmpty()) {
            // Se userIcon è una risorsa locale (es: "img_trollface")
            val resId = holder.profilePic.context.resources.getIdentifier(
                participant.userIcon, "drawable", holder.profilePic.context.packageName
            )
            if (resId != 0) {
                holder.profilePic.setImageResource(resId)
            } else {
                holder.profilePic.setImageResource(R.drawable.ic_sfide)
            }
        } else {
            holder.profilePic.setImageResource(R.drawable.ic_sfide)
        }

        holder.username.text = participant.username
    }

    override fun getItemCount(): Int = participants.size
}