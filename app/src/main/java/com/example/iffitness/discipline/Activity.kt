package com.example.iffitness.discipline

import android.graphics.Bitmap

class Activity {
    var title: String = ""
    var sport: String = ""
    var activity: String = ""
    var metrics: Map<String, Float> = emptyMap()
    var date: String = ""
    var percorso: Bitmap? = null
    var routeDescription: String = "" // Nuovo campo per partenza-arrivo

    constructor(
        title: String,
        sport: String,
        activity: String,
        metrics: Map<String, Float>,
        date: String,
        percorso: Bitmap? = null,
        routeDescription: String = "" // Inizializza il nuovo campo
    ) {
        this.title = title
        this.sport = sport
        this.activity = activity
        this.metrics = metrics
        this.date = date
        this.percorso = percorso
        this.routeDescription = routeDescription
    }
}