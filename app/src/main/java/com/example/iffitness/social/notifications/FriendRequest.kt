package com.example.iffitness.social.notifications

class FriendRequest (
    val username: String,
    val usericon: String,
){
    fun getUserName(): String {
        return username
    }

    fun getUserIcon(): String {
        return usericon
    }

    companion object{
        val sampleFriendRequests = mutableListOf(
            FriendRequest(
                username = "MarioRossi62",
                usericon = "img_nunu_pic"
            ),
            FriendRequest(
                username = "AnnaVerdi",
                usericon = "ic_user_bob"
            ),
            FriendRequest(
                username = "GiuliaNeri",
                usericon = "ic_user_carol"
            ),
            FriendRequest(
                username = "LucaBianchi",
                usericon = "ic_user_dave"
            ),
        )
    }
}