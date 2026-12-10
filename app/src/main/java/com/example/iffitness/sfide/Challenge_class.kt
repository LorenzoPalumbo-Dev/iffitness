package com.example.iffitness.sfide

import android.os.Build
import androidx.annotation.RequiresApi
import com.example.iffitness.UserManager
import java.io.Serializable
import java.time.LocalDate
import java.time.temporal.ChronoUnit

data class Challenge_class(
    val nome: String,
    var dataOdierna: String, // Formato "dd/MM/yyyy"
    val dataSelezionata: String, // Formato "dd/MM/yyyy"
    val sport: String,
    val attivita: String,
    var parametroExtra: Int,
    var metrica: String,
    var partecipanti: MutableList<UserManager.User> = mutableListOf()) : Serializable {
    @RequiresApi(Build.VERSION_CODES.O)
    fun giorniRimanenti(): Int {

        // Divide la data in giorno, mese, anno
        val parts = dataSelezionata.split("/")

        val giorno = parts[0].toInt()
        val mese = parts[1].toInt()
        val anno = parts[2].toInt()

        // Crea un oggetto LocalDate direttamente
        val dataSfida = LocalDate.of(anno, mese, giorno)

        val oggi = LocalDate.now() // Ottieni la data corrente


        // Calcola i giorni rimanenti tra oggi e la data della sfida
        val giorniRimanenti = ChronoUnit.DAYS.between(oggi, dataSfida).toInt()
        return giorniRimanenti

    }
}
