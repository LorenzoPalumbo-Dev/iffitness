package com.example.iffitness

import android.graphics.drawable.Icon

class SportManager {

    data class Sport(
        val imageResId: Int, // ID della risorsa immagine
        val imageIconResId: Int, // ID della risorsa icona (opzionale)
        val activities: List<String>, // Lista di attività
        val metrics: Map<String, List<String>> // Mappa attività -> metriche
    )

    companion object {
        val sports = mapOf(
            "Camminata" to Sport(
                imageResId = R.drawable.img_challenge_walking,
                imageIconResId = R.drawable.ic_camminata,
                activities = listOf("Passeggiata"),
                metrics = mapOf("Passeggiata" to listOf("km", "min"))
            ),
            "Corsa" to Sport(
                imageResId = R.drawable.img_challenge_running,
                imageIconResId = R.drawable.ic_attivita,
                activities = listOf("Jogging", "Sprint"),
                metrics = mapOf(
                    "Jogging" to listOf("km", "min"),
                    "Sprint" to listOf("m", "sec")
                )
            ),
            "Ciclismo" to Sport(
                imageResId = R.drawable.img_challenge_ciglingsfter,
                imageIconResId = R.drawable.ic_ciclismo,
                activities = listOf("Bici su strada", "Mountain bike"),
                metrics = mapOf(
                    "Bici su strada" to listOf("km", "min"),
                    "Mountain bike" to listOf("km", "min")
                )
            ),
            "Calcio" to Sport(
                imageResId = R.drawable.img_challenge_football,
                imageIconResId = R.drawable.ic_calcio,
                activities = listOf("Partita", "Allenamento"),
                metrics = mapOf(
                    "Partita" to listOf("goal", "min"),
                    "Allenamento" to listOf("esercizi", "min")
                )
            ),
            "Pallacanestro" to Sport(
                imageResId = R.drawable.img_challenge_basket,
                imageIconResId = R.drawable.ic_basket,
                activities = listOf("Partita", "Tiri liberi"),
                metrics = mapOf(
                    "Partita" to listOf("punti", "min"),
                    "Tiri liberi" to listOf("tiri", "min")
                )
            ),
            "Pallavolo" to Sport(
                imageResId = R.drawable.img_challenge_volleyball,
                imageIconResId = R.drawable.ic_pallavolo,
                activities = listOf("Partita", "Allenamento"),
                metrics = mapOf(
                    "Partita" to listOf("punti", "min"),
                    "Allenamento" to listOf("esercizi", "min")
                )
            ),
            "Tennis" to Sport(
                imageResId = R.drawable.img_challenge_tennis,
                imageIconResId = R.drawable.ic_tennis,
                activities = listOf("Partita singolo", "Partita doppio"),
                metrics = mapOf(
                    "Partita singolo" to listOf("set", "min"),
                    "Partita doppio" to listOf("set", "min")
                )
            ),
            "Nuoto" to Sport(
                imageResId = R.drawable.img_challenge_swimming,
                imageIconResId = R.drawable.ic_nuoto,
                activities = listOf("Stile libero", "Dorso"),
                metrics = mapOf(
                    "Stile libero" to listOf("vasche", "min"),
                    "Dorso" to listOf("vasche", "min")
                )
            ),
            "Pesi" to Sport(
                imageResId = R.drawable.img_challenge_gym,
                imageIconResId = R.drawable.ic_pesi,
                activities = listOf("Sollevamento pesi", "Allenamento funzionale"),
                metrics = mapOf(
                    "Sollevamento pesi" to listOf("kg", "ripetizioni"),
                    "Allenamento funzionale" to listOf("esercizi", "min")
                )
            )
        )
    }
}