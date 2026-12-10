package com.example.iffitness

import com.example.iffitness.social.notifications.Notification
import com.example.iffitness.social.notifications.Notification.Companion.notificationsSample
import com.example.iffitness.discipline.Activity
import com.example.iffitness.social.Post.Companion.postListAdmin
import com.example.iffitness.social.Post.Companion.postListMarioRossi
import com.example.iffitness.social.notifications.FriendRequest.Companion.sampleFriendRequests
import com.example.iffitness.discipline.Chart
import com.example.iffitness.social.Comment
import com.example.iffitness.social.Post
import com.example.iffitness.obbiettivi.Goal
import com.example.iffitness.sfide.Challenge_class
import com.example.iffitness.social.notifications.FriendRequest


class UserManager {
    data class User(
        var username: String,
        var email: String,
        var password: String,
        var nome: String? = null,
        var genere: String? = null,
        var nazione: String? = null,
        var descrizione: String? = null,
        var altezza: Float? = null,
        var peso: Float? = null,
        var eta: Int? = null,
        var isPrivateProfile: Boolean = false,
        var favoriteActivities: List<String>? = null,
        var calorieGiornaliere: Int? = null,
        var userIcon: String? = null,
        var postList: MutableList<Post>? = null,
        var goals: MutableList<Goal>? = null,
        var activities: MutableList<Activity>? = null,
        var charts: MutableList<Chart>? = null,
        var sports: MutableList<String>? = null,
        var friendRequests: MutableList<FriendRequest>? = null,
        var friends: MutableList<String>? = null,
        var notifications: MutableList<Notification>? = null,
        var challenges: MutableList<Challenge_class>? = null
    ) {
        fun setPersonalData(genere: String, altezza: Float, peso: Float, eta: Int) {
            this.genere = genere
            this.eta = eta
            this.peso = peso
            this.altezza = altezza
        }

        fun setAccountData(username: String, email: String, password: String) {
            this.username = username
            this.email = email
            this.password = password
        }

        fun updateFavoriteActivities(activities: List<String>) {
            this.favoriteActivities = activities
        }
    }

    companion object {
        private val users: MutableList<User> = mutableListOf(
            // Kotlin
            User(
                username = "admin",
                email = "admin@example.com",
                password = "1234",
                postList = postListAdmin,
                nome = "Macho man",
                genere = "Donna",
                nazione = "Italia",
                descrizione = "Ciao a tutti! Il mio nome è Admin, e mi piace tanto mangiare la pizza kebab",
                altezza = 120f,
                peso = 76f,
                eta = 20,
                isPrivateProfile = false,
                favoriteActivities = listOf("Camminata", "Corsa", "Ciclismo"),
                calorieGiornaliere = 2700,
                userIcon = "img_trollface",
                goals = mutableListOf(
                    Goal("Corsa mattutina", 5f, "Corsa", "Jogging", "km"),
                    Goal("Allenamento in bici", 20f, "Ciclismo", "Bici su strada", "km"),
                    Goal("Nuoto serale", 10f, "Nuoto", "Stile libero", "vasche")
                ),
                activities = mutableListOf(
                    Activity(
                        "Jogging mattutino",
                        "Corsa",
                        "Jogging",
                        mapOf("km" to 5f, "calorie" to 300f),
                        "01/10/2023"
                    ),
                    Activity(
                        "Partita di calcio",
                        "Calcio",
                        "Partita",
                        mapOf("goal" to 4f, "assist" to 2f),
                        "02/10/2023"
                    )
                ),
                charts = mutableListOf(
                    Chart("Progressi corsa", "Corsa", "Jogging", "km", "line"),
                    Chart("Statistiche calcio", "Calcio", "Partita", "goal", "bar")
                ),
                sports = mutableListOf("Corsa", "Calcio", "Ciclismo"),
                friendRequests = sampleFriendRequests,
                notifications = notificationsSample
            ),
            User(
                username = "MarioRossi62",
                email = "MarioRossi62@example.com",
                password = "1234",
                postList = postListMarioRossi,
                nome = "Mario",
                genere = "Donna",
                nazione = "Romania",
                descrizione = "Ciao a tutti! Il mio nome è Mario, di cognome faccio Rossi e bla bla bla e ancora bla",
                altezza = 160f,
                peso = 150f,
                eta = 70,
                isPrivateProfile = false,
                favoriteActivities = listOf("Calcio", "Pallacanestro", "Pallavolo"),
                calorieGiornaliere = 8500,
                userIcon = "img_nunu_pic",
                goals = mutableListOf(
                    Goal("Corsa mattutina", 5f, "Corsa", "Corsa", "km"),
                    Goal("Allenamento in bici", 20f, "Ciclismo", "Bici", "km"),
                    Goal("Nuoto serale", 10f, "Nuoto", "Nuoto", "laps")
                ),
                activities = mutableListOf(
                    Activity(
                        "Jogging mattutino",
                        "Corsa",
                        "Jogging",
                        mapOf("km" to 5f, "calorie" to 300f),
                        "01/10/2023"
                    ),
                    Activity(
                        "Partita di calcio",
                        "Calcio",
                        "Partita",
                        mapOf("goal" to 4f, "assist" to 2f),
                        "02/10/2023"
                    )
                ),
                charts = mutableListOf(
                    Chart("Progressi corsa", "Corsa", "Jogging", "km", "line"),
                    Chart("Statistiche calcio", "Calcio", "Partita", "goal", "bar")
                ),
                sports = mutableListOf("Corsa", "Calcio", "Ciclismo"),
                friendRequests = sampleFriendRequests,
                notifications = notificationsSample
            ),
            User("LucaBianchi", "luca.bianchi@example.com", "password2"),
            User("AnnaVerdi", "anna.verdi@example.com", "password3"),
            User("GiuliaNeri", "giulia.neri@example.com", "password4")
        )

        var currentUser: User? = null

        fun addUser(user: User): Boolean {
            if (users.any { it.username == user.username }) {
                return false // Utente già esistente
            }
            users.add(user)
            return true
        }

        fun authenticate(username: String, password: String): Boolean {
            val user = users.find { it.username == username && it.password == password }
            if (user != null) {
                currentUser = user
                return true
            }
            return false // Autenticazione fallita
        }

        fun getUser(username: String): User? {
            return users.find { it.username == username }
        }

        fun getUsers(): List<User> {
            return users
        }

        fun getGoalsForSport(sport: String): List<Goal> {
            return currentUser?.goals?.filter { it.sport == sport } ?: emptyList()
        }

    }
}