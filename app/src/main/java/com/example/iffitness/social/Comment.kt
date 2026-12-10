package com.example.iffitness.social

class Comment(
    private var nomeUtente: String,
    private var testo: String,
    private var userIcon: String // user icon as String
) {
    fun getNomeUtente(): String = nomeUtente
    fun getTesto(): String = testo
    fun getUserIcon(): String = userIcon
    fun setUserIcon(icon: String) { userIcon = icon }

    companion object{
        // Example comments with random user icons from drawable resources
        val comments1 = mutableListOf(
            Comment("MarioRossi62", "Great post!", "img_nunu_pic"),
            Comment("Bob", "I agree!", "donna"),
            Comment("Charlie", "Nice picture!", "donna")
        )
        val comments2 = mutableListOf(
            Comment("Dylan", "Wow!", "donna"),
            Comment("Eve", "Interesting!", "donna"),
            Comment("Frank", "Love this!", "donna")
        )
        val comments3 = mutableListOf(
            Comment("Gina", "Amazing!", "donna"),
            Comment("Henry", "So cool!", "donna"),
            Comment("Ivy", "Awesome post!", "donna")
        )
    }
}