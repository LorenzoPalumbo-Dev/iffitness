package com.example.iffitness.discipline

import android.content.Context
import android.graphics.Bitmap
import android.util.Log
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.iffitness.R
import com.example.iffitness.UserManager
import androidx.appcompat.app.AlertDialog

class ActivitiesAdapter(
    private val context: Context,
    private var activities: List<Activity>
) : RecyclerView.Adapter<ActivitiesAdapter.ActivityViewHolder>() {

    class ActivityViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val activityTitle: TextView = view.findViewById(R.id.activityTitle)
        val activityDate: TextView = view.findViewById(R.id.activityDate)
        val activityType: TextView = view.findViewById(R.id.activityType)
        val metricsContainer: LinearLayout = view.findViewById(R.id.metricsContainer)
        val percorso: ImageView = view.findViewById(R.id.percorso)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ActivityViewHolder {
        val view = LayoutInflater.from(context)
            .inflate(R.layout.discipline_item_activity, parent, false)
        return ActivityViewHolder(view)
    }


    override fun onBindViewHolder(holder: ActivityViewHolder, position: Int) {
        val activity = activities[position]

        holder.activityTitle.text = activity.title
        holder.activityDate.text = activity.date
        holder.activityType.text = activity.activity

        holder.metricsContainer.removeAllViews()
        for ((metricName, metricValue) in activity.metrics) {
            val metricView = LayoutInflater.from(context)
                .inflate(R.layout.discipline_item_metrica, holder.metricsContainer, false)
            val metricNameTextView = metricView.findViewById<TextView>(R.id.metric)
            metricNameTextView.text = "${metricValue} ${metricName}"
            holder.metricsContainer.addView(metricView)
        }

        if (activity.percorso != null) {
            val scaledBitmap = Bitmap.createScaledBitmap(activity.percorso!!, 120, 120, true)
            holder.percorso.setImageBitmap(scaledBitmap)

            // Listener per il clic sull'immagine
            holder.percorso.setOnClickListener {
                val dialogView = FrameLayout(context)
                val displayMetrics = context.resources.displayMetrics
                val dialogWidth = (displayMetrics.widthPixels * 0.9).toInt()
                val reouteWidth = (displayMetrics.widthPixels * 0.85).toInt()

                val dialogImage = ImageView(context).apply {
                    setImageBitmap(activity.percorso) // Usa la bitmap originale
                    layoutParams = FrameLayout.LayoutParams(reouteWidth, reouteWidth).apply {
                        gravity = Gravity.CENTER
                    }
                }

                // Rimuovi il genitore precedente se esiste
                dialogView.parent?.let { (it as ViewGroup).removeView(dialogView) }

                dialogView.layoutParams = FrameLayout.LayoutParams(dialogWidth, dialogWidth)
                dialogView.addView(dialogImage)

                AlertDialog.Builder(context)
                    .setView(dialogView)
                    .create()
                    .show()
            }
        } else {
            holder.percorso.setImageDrawable(null)
        }
    }
    override fun getItemCount(): Int = activities.size

    fun updateData(newActivities: List<Activity>) {
        activities = newActivities
        notifyDataSetChanged()
    }
}