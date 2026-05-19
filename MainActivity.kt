package com.leohan.booster

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.os.PowerManager
import android.os.Build
import android.provider.Settings
import android.app.NotificationManager
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { LeohanBoosterApp() }
    }
}

data class FeatureItem(val title: String, val desc: String)

@Composable
fun LeohanBoosterApp() {
    val context = LocalContext.current
    val activity = context as Activity

    val features = listOf(
        FeatureItem("Cleaner", "Open storage settings and guide users to remove junk files."),
        FeatureItem("Block Notifications", "Request Do Not Disturb access and mute during games."),
        FeatureItem("FPS Optimizer", "Show game-mode tips and device performance info."),
        FeatureItem("Quick Launch", "Launch favorite games from one place."),
        FeatureItem("Other Tools", "Brightness, volume, battery, and focus shortcuts.")
    )

    MaterialTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFF0E1116))
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = "Leohan Booster",
                color = Color.White,
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Android 11–15",
                color = Color(0xFF9AA4B2)
            )

            BoosterActions(activity = activity, context = context)

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(bottom = 24.dp)
            ) {
                items(features) { f ->
                    Card(
                        colors = CardDefaults.cardColors(containerColor = Color(0xFF171C24))
                    ) {
                        Column(
                            modifier = Modifier.fillMaxWidth().padding(16.dp)
                        ) {
                            Text(
                                text = f.title,
                                color = Color.White,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.SemiBold
                            )
                            Spacer(Modifier.height(6.dp))
                            Text(
                                text = f.desc,
                                color = Color(0xFFD0D7E2)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun BoosterActions(activity: Activity, context: Context) {
    var dndEnabled by remember { mutableStateOf(false) }

    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Button(
            onClick = {
                val intent = Intent(Settings.ACTION_INTERNAL_STORAGE_SETTINGS)
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                context.startActivity(intent)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Open Cleaner")
        }

        Button(
            onClick = {
                val intent = Intent(Settings.ACTION_NOTIFICATION_POLICY_ACCESS_SETTINGS)
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                context.startActivity(intent)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Allow Notification Block")
        }

        Button(
            onClick = {
                dndEnabled = !dndEnabled
                val nm = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                    if (nm.isNotificationPolicyAccessGranted) {
                        nm.setInterruptionFilter(
                            if (dndEnabled)
                                NotificationManager.INTERRUPTION_FILTER_NONE
                            else
                                NotificationManager.INTERRUPTION_FILTER_ALL
                        )
                    }
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(if (dndEnabled) "Disable DND Mode" else "Enable DND Mode")
        }

        Button(
            onClick = {
                val intent = Intent(Settings.ACTION_BATTERY_SAVER_SETTINGS)
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                context.startActivity(intent)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Battery / Performance")
        }
    }
}