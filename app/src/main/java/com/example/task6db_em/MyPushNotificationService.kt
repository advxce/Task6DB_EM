package com.example.task6db_em

import com.google.firebase.messaging.FirebaseMessagingService

class MyPushNotificationService: FirebaseMessagingService() {
    override fun onNewToken(token: String) {
        super.onNewToken(token)
        println("token $token")
    }
}