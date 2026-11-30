package au.edu.jcu.memorymate.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun LandingScreen(
    onStartLearning: () -> Unit,
    onViewStats: () -> Unit,
    onOpenSettings: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "MemoryMate",
            fontSize = 40.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(text = "Learn new words through memory matching.", fontSize = 18.sp)

        Spacer(modifier = Modifier.height(48.dp))

        Button(
            onClick = onStartLearning,
            modifier = Modifier.fillMaxWidth().height(56.dp)
        ) {
            Text("Start Learning", fontSize = 20.sp)
        }

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedButton(onClick = onViewStats, modifier = Modifier.fillMaxWidth()) {
            Text("View Statistics")
        }

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedButton(onClick = onOpenSettings, modifier = Modifier.fillMaxWidth()) {
            Text("Settings")
        }
    }
}