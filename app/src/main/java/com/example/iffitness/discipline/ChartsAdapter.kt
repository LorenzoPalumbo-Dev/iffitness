package com.example.iffitness.discipline

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.iffitness.R
import kotlin.collections.get
import androidx.appcompat.app.AlertDialog

class ChartsAdapter(
    private val context: Context,
    private var charts: List<Chart>
) : RecyclerView.Adapter<ChartsAdapter.ChartViewHolder>() {

    class ChartViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val chartTitle: TextView = view.findViewById(R.id.chartTitle)
        val chartActivity: TextView = view.findViewById(R.id.chartActivity)
        val chartMetric: TextView = view.findViewById(R.id.chartMetric)
        val chartType: TextView = view.findViewById(R.id.chartType)
        val chartImage: ImageView = view.findViewById(R.id.chart)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ChartViewHolder {
        val view = LayoutInflater.from(context)
            .inflate(R.layout.discipline_item_chart, parent, false)
        return ChartViewHolder(view)
    }

    override fun onBindViewHolder(holder: ChartViewHolder, position: Int) {
        val chart = charts[position]

        holder.chartTitle.text = chart.title
        holder.chartActivity.text = chart.activity
        holder.chartMetric.text = chart.metrica
        holder.chartType.text = "${chart.type} chart"

        chart.chart?.let { mpChart ->
            // Imposta le dimensioni del grafico
            mpChart.layout(0, 0, 500, 500)
            val bitmap = Bitmap.createBitmap(500, 500, Bitmap.Config.ARGB_8888)
            val canvas = Canvas(bitmap)
            mpChart.draw(canvas) // Disegna il grafico sul canvas
            holder.chartImage.setImageBitmap(bitmap) // Imposta il bitmap nell'ImageView

            // Listener per il clic sull'immagine
            holder.chartImage.setOnClickListener {
                val dialogView = FrameLayout(context)
                val displayMetrics = context.resources.displayMetrics
                val dialogWidth = (displayMetrics.widthPixels * 0.9).toInt()
                val chartWidth = (displayMetrics.widthPixels * 0.85).toInt()

                val dialogChart = ImageView(context).apply {
                    val bitmap = Bitmap.createBitmap(chartWidth, chartWidth, Bitmap.Config.ARGB_8888)
                    val canvas = Canvas(bitmap)
                    chart.chart?.apply {
                        layout(0, 0, chartWidth, chartWidth) // Imposta le dimensioni del grafico
                        draw(canvas) // Disegna il grafico sul canvas
                    }
                    setImageBitmap(bitmap) // Imposta il bitmap nell'ImageView
                    layoutParams = FrameLayout.LayoutParams(chartWidth, chartWidth).apply {
                        gravity = Gravity.CENTER
                    }
                }

                // Rimuovi il genitore precedente se esiste
                dialogChart.parent?.let { (it as ViewGroup).removeView(dialogChart) }

                dialogView.layoutParams = FrameLayout.LayoutParams(dialogWidth, dialogWidth)
                dialogView.addView(dialogChart) // Aggiungi il grafico al dialog

                AlertDialog.Builder(context)
                    .setView(dialogView)
                    .create()
                    .show()
            }
        } ?: run {
            holder.chartImage.setImageResource(R.drawable.ic_attivita) // Placeholder se il grafico non è disponibile
        }
    }

    override fun getItemCount(): Int = charts.size

    fun updateData(newCharts: List<Chart>) {
        charts = newCharts
        notifyDataSetChanged()
    }
}