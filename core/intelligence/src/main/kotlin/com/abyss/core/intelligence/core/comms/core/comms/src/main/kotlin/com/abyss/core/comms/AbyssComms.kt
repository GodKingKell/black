package com.abyss.core.comms

import android.content.Context
import com.google.android.gms.wearable.Wearable
import kotlinx.coroutines.tasks.await

object AbyssPaths {
    const val PING = "/abyss/ping"
}

object AbyssComms {
    /** Sends text to every connected node. Returns how many nodes received it. */
    suspend fun send(context: Context, path: String, text: String): Int {
        val nodes = Wearable.getNodeClient(context).connectedNodes.await()
        val client = Wearable.getMessageClient(context)
        nodes.forEach { client.sendMessage(it.id, path, text.toByteArray()).await() }
        return nodes.size
    }
}
