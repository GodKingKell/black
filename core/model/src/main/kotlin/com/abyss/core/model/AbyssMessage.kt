package com.abyss.core.model

data class AbyssMessage(
    val id: Long = System.currentTimeMillis(),
    val sender: Sender,
    val text: String
)

enum class Sender { USER, ABYSS, SYSTEM }
