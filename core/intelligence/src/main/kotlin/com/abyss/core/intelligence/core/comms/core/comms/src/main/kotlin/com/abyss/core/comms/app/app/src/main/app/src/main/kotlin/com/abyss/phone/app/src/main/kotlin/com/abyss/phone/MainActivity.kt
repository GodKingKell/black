package com.abyss.phone

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.abyss.core.comms.AbyssComms
import com.abyss.core.comms.AbyssPaths
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MaterialTheme { Screen() } }
    }
}

@Composable
fun Screen() {
    val ctx = LocalContext.current
    val scope = rememberCoroutineScope()
    var status by remember { mutableStateOf("") }
    Column(
        Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Abyss Core", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(16.dp))
        Text("From watch: ${Inbox.last}")
        Spacer(Modifier.height(16.dp))
        Button(onClick = {
            scope.launch {
                status = try {
                    val n = AbyssComms.send(ctx, AbyssPaths.PING, "Hello from phone")
                    "Sent to $n device(s)"
                } catch (e: Exception) { "Send failed: ${e.message}" }
            }
        }) { Text("Ping watch") }
        Text(status)
    }
}
