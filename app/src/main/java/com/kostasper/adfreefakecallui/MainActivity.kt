package com.kostasper.adfreefakecallui

import android.media.MediaPlayer
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import com.kostasper.adfreefakecallui.R
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AudioCallApp()
        }
    }
}

@Composable
fun PulsingButton(color: Color, symbol: String, onClick: () -> Unit) {
    val infiniteTransition = rememberInfiniteTransition(label = "pulse")
    val scale by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = 1.1f,
        animationSpec = infiniteRepeatable(
            animation = tween(1000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "scale"
    )

    Button(
        onClick = onClick,
        modifier = Modifier
            .size(80.dp)
            .graphicsLayer(scaleX = scale, scaleY = scale),
        shape = CircleShape,
        colors = ButtonDefaults.buttonColors(containerColor = color)
    ) {
        Text(symbol, fontSize = 30.sp, color = Color.White)
    }
}

@Composable
fun AudioCallApp() {
    val context = LocalContext.current
    var name by remember { mutableStateOf("") }
    var isCalling by remember { mutableStateOf(false) }
    var player by remember { mutableStateOf<MediaPlayer?>(null) }

    if (isCalling) {
        // CALL SCREEN
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFF121212)),
            contentAlignment = Alignment.TopCenter
        ) {
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Column(
                    modifier = Modifier.padding(top = 100.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(text = "Incoming Call", color = Color.LightGray, fontSize = 20.sp)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(text = name, color = Color.White, fontSize = 42.sp, fontWeight = FontWeight.Bold)
                }

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 80.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    PulsingButton(color = Color(0xFFE91E63), symbol = "✕") {
                        player?.stop()
                        player?.release()
                        player = null
                        isCalling = false
                    }

                    PulsingButton(color = Color(0xFF4CAF50), symbol = "✓") {
                        player?.stop()
                        player?.release()
                        player = null
                        isCalling = false
                    }
                }
            } // End of Column
        } // End of Box
    } else {
        // SETUP SCREEN (The preparing the call section)
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
                modifier = Modifier.padding(20.dp)
            ) {
                TextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("Enter Name") }
                )
                Spacer(modifier = Modifier.height(20.dp))
                Button(onClick = {
                    player = MediaPlayer.create(context, R.raw.hahaha).apply {
                        isLooping = true
                        start()
                    }
                    isCalling = true
                }) {
                    Text("Start Call")
                }
            }
        }
    }
}
