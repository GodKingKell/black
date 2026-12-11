package com.abyss.phone

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.abyss.core.comms.AbyssPaths
import com.google.android.gms.wearable.MessageEvent
import com.google.android.gms.wearable.WearableListenerService

object Inbox { var last by mutableStateOf("Nothing yet") }

class PingListener : WearableListenerService() {
    override fun onMessageReceived(event: MessageEvent) {
        if (event.path == AbyssPaths.PING) Inbox.last = String(event.data)
    }
}
