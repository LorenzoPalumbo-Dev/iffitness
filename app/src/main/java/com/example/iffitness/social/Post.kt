package com.example.iffitness.social

import java.io.Serializable
import com.example.iffitness.discipline.Activity
import com.example.iffitness.social.Comment.Companion.comments1
import com.example.iffitness.social.Comment.Companion.comments2
import com.example.iffitness.social.Comment.Companion.comments3
import com.example.iffitness.social.Comment.Companion

class Post(
    private var userIcon: String,
    private var userName: String,
    private var title: String,
    private var activityType: String,
    private var activity: Activity? = null,
    private var daysAgo: Int,
    private var description: String,
    private var images: ArrayList<String> = ArrayList(),
    private var numLikes: Int,
    private var isLiked: Boolean = false,
    private var comments: MutableList<Comment> = mutableListOf()
):Serializable {

    //IMMAGINI
    fun getImages(): List<String> {
        return images
    }
    fun getFirstImg(): String {
        return this.images.first();
    }

    fun getUserIcon(): String {
        return userIcon
    }

    fun setUserIcon(userIcon: String) {
        this.userIcon = userIcon
    }

    //NOME UTENTE
    fun getUserName(): String {
        return userName
    }

    fun setUserName(userName: String) {
        this.userName = userName
    }

    //TITOLO
    fun getTitle(): String {
        return title
    }

    fun setTitle(title: String) {
        this.title = title
    }

    //TIPO ATTIVITA'
    fun getActivityType(): String {
        return activityType
    }
    fun setActivityType(activityType: String) {
        this.activityType = activityType
    }

    //DATA CARICAMENTO
    fun getDaysAgo(): Int {
        return daysAgo
    }

    fun setDaysAgo(daysAgo: Int) {
        this.daysAgo = daysAgo
    }

    //DESCRIZIONE
    fun getDescription(): String {
        return description
    }

    fun setDescription(description: String) {
        this.description = description
    }

    //LIKES
    fun getNumlikes(): Int {
        return numLikes
    }

    fun setNumlikes(n: Int) {
        this.numLikes = n
    }

    fun isLiked(): Boolean {
        return isLiked
    }

    fun setLiked(liked: Boolean) {
        isLiked = liked
    }

    fun getComments(): MutableList<Comment> {
        return comments
    }

    fun getActivity(): Activity? {
        return activity
    }

    companion object{
        // Crea una lista di esempio di oggetti Post
        val postListAdmin = mutableListOf(
            Post(
                userIcon = "img_trollface",
                userName = "admin",
                title = "Ciao",
                activityType = "Corsa",
                activity = Activity(
                    "Jogging mattutino",
                    "Corsa",
                    "Jogging",
                    mapOf("km" to 5f, "calorie" to 300f),
                    "01/10/2023"
                ),
                daysAgo = 2,
                description = "ciaoooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooo",
                images = arrayListOf("ic_iffitness", "ic_heart", "ic_iffitness"),
                numLikes = 1000,
                comments = comments1
            ),
            Post(
                userIcon = "img_trollface",
                userName = "admin",
                title = "Banana Banana banana",
                activityType = "Corsa",
                activity = Activity(
                    "Jogging mattutino",
                    "Corsa",
                    "Jogging",
                    mapOf("km" to 5f, "calorie" to 300f),
                    "01/10/2023"
                ),
                daysAgo = 10,
                description = "ciaoooooo",
                images = arrayListOf("ic_iffitness", "ic_iffitness", "ic_iffitness"),
                numLikes = 1000,
                comments = comments2
            ),
            Post(
                userIcon = "img_trollface",
                userName = "admin",
                title = "Banana Banana banana",
                activityType = "Calcio",
                activity = Activity(
                    "Jogging mattutino",
                    "Corsa",
                    "Jogging",
                    mapOf("km" to 5f, "calorie" to 300f),
                    "01/10/2023"
                ),
                daysAgo = 10,
                description = "ciaoooooofhdasujfdasojfaddioajfoiadsjfdaiosjfdoasifjdasoijfdsjfodasijoadsjdoasifjds",
                images = arrayListOf("ic_iffitness", "ic_iffitness", "ic_iffitness"),
                numLikes = 1000,
                comments = comments3
            )
        )
        val postListMarioRossi = mutableListOf(
            Post(
                userIcon = "img_nunu_pic",
                userName = "MarioRossi62",
                title = "Titolo del Post 2",
                activityType = "Corsa",
                activity =  Activity(
                    "Partita di calcio",
                    "Calcio",
                    "Partita",
                    mapOf("goal" to 4f, "assist" to 2f),
                    "02/10/2023"
                ),
                daysAgo = 10,
                description = "ciaoooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooo",
                images = arrayListOf("ic_iffitness", "ic_heart", "ic_iffitness"),
                numLikes = 1000,
                comments = comments1
            ),
            Post(
                userIcon = "img_nunu_pic",
                userName = "MarioRossi62",
                title = "Titolo del Post 2",
                activityType = "Corsa",
                activity = Activity(
                    "Jogging mattutino",
                    "Corsa",
                    "Jogging",
                    mapOf("km" to 5f, "calorie" to 300f),
                    "01/10/2023"
                ),
                daysAgo = 10,
                description = "ciaoooooo",
                images = arrayListOf("ic_iffitness", "ic_iffitness", "ic_iffitness"),
                numLikes = 1000,
                comments = comments2
            ),
            Post(
                userIcon = "img_nunu_pic",
                userName = "MarioRossi62",
                title = "Titolo del Post 2",
                activityType = "Tennis",
                activity =  Activity(
                    "Partita di calcio",
                    "Calcio",
                    "Partita",
                    mapOf("goal" to 4f, "assist" to 2f),
                    "02/10/2023"
                ),
                daysAgo = 10,
                description = "ciaoooooofhdasujfdasojfaddioajfoiadsjfdaiosjfdoasifjdasoijfdsjfodasijoadsjdoasifjds",
                images = arrayListOf("ic_iffitness", "ic_iffitness", "ic_iffitness"),
                numLikes = 1000,
                comments = comments3
            )
        )
    }
}
