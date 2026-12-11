package com.abyss.core.intelligence

import com.abyss.core.model.AbyssMessage
import com.abyss.core.model.Sender

interface AiProvider {
    val name: String
    suspend fun reply(history: List<AbyssMessage>): AbyssMessage
}

class EchoProvider : AiProvider {
    override val name = "Echo (test)"
    override suspend fun reply(history: List<AbyssMessage>): AbyssMessage {
        val last = history.lastOrNull { it.sender == Sender.USER }?.text ?: ""
        return AbyssMessage(sender = Sender.ABYSS, text = "Abyss heard: $last")
    }
}
