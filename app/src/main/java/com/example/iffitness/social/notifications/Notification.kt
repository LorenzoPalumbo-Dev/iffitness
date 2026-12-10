package com.example.iffitness.social.notifications

data class Notification(

    val username: String,
    val usericon: String,
    val timestamp: Long, //minuti
    val type: String, //like, commento, follow, post, sfida
){
    companion object{
        // Example notifications with random user icons from drawable resources
        val notificationsSample =  mutableListOf(
            Notification("MarioRossi62", "img_nunu_pic", 2, "Ha messo like a un tuo post"),
            Notification("bob", "https://example.com/bob.png", 5, "Ha messo like a un tuo post"),
            Notification("carol", "https://example.com/carol.png", 10, "Ha messo like a un tuo post"),
            Notification("dave", "https://example.com/dave.png", 15, "Ha commentato il tuo post: Grande zio"),
            Notification("eve", "https://example.com/eve.png", 20, "Ha commentato il tuo post: Forza Juventus!"),
        )
    }
}