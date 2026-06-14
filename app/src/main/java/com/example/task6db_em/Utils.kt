package com.example.task6db_em

import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter

fun convertMillisToDateString(timestamp: String): String {
    return try {

        val millis = timestamp.toLong()
        val instant = Instant.ofEpochMilli(millis)
        val dateTime = instant.atZone(ZoneId.systemDefault()).toLocalDateTime()
        val formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm")
        dateTime.format(formatter)
    } catch (e: Exception) {
        "Incorrect data"
    }
}