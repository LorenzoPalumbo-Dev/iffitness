package com.example.iffitness.obbiettivi

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ProgressBar
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.iffitness.R

class GoalsAdapter(
    private var goals: MutableList<Goal>
) : RecyclerView.Adapter<GoalsAdapter.GoalViewHolder>() {

    class GoalViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val title: TextView = view.findViewById(R.id.goalTitle)
        val activity: TextView = view.findViewById(R.id.goalActivity) // Nuovo campo
        val timeframe: TextView = view.findViewById(R.id.goalTimeframe)
        val progress: TextView = view.findViewById(R.id.goalProgress)
        val percentageProgress: TextView = view.findViewById(R.id.goalProgressPercentage)
        val circularProgress: ProgressBar = view.findViewById(R.id.circularProgressBar) // Campo per la progressione circolare
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): GoalViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.goals_item_goal, parent, false)
        return GoalViewHolder(view)
    }

    override fun onBindViewHolder(holder: GoalViewHolder, position: Int) {
        val goal = goals[position]
        holder.title.text = goal.title
        holder.activity.text = goal.activity // Imposta l'attività
        holder.timeframe.text = "${goal.timeStart} - ${goal.timeLimit}"
        holder.progress.text = "${goal.progress}/${goal.goal} ${goal.metrica}"
        holder.percentageProgress.text = "${goal.progressPercentage().toInt()}%"
        holder.circularProgress.progress = goal.progressPercentage().toInt() // Imposta la progressione circolare
    }

    override fun getItemCount(): Int = goals.size

    fun updateData(newGoals: MutableList<Goal>) {
        goals = newGoals
        notifyDataSetChanged()
    }
}