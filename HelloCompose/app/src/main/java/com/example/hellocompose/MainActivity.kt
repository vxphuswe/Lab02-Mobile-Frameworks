package com.example.hellocompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

const val STUDENT_NAME = "Võ Xuân Phú"
const val STUDENT_ID = "24090006"

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    CounterScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

/** Màn hình chính: tiêu đề + bộ đếm. State được quản lý bằng remember + mutableStateOf. */
@Composable
fun CounterScreen(modifier: Modifier = Modifier) {
    var count by remember { mutableStateOf(0) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Header(framework = "Jetpack Compose")

        Spacer(Modifier.height(40.dp))

        // Bonus: nhấn giữ con số để reset (long-press)
        Text(
            text = count.toString(),
            fontSize = 96.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.pointerInput(Unit) {
                detectTapGestures(onLongPress = { count = 0 })
            }
        )
        Text(
            text = "Nhấn giữ con số để reset",
            style = MaterialTheme.typography.bodySmall
        )

        Spacer(Modifier.height(40.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            // Bonus: không cho giá trị âm -> nút "−" bị vô hiệu khi count = 0
            Button(onClick = { count-- }, enabled = count > 0) {
                Text("−", fontSize = 24.sp)
            }
            OutlinedButton(onClick = { count = 0 }) {
                Text("Reset", fontSize = 18.sp)
            }
            Button(onClick = { count++ }) {
                Text("+", fontSize = 24.sp)
            }
        }
    }
}

@Composable
fun Header(framework: String) {
    Text(
        text = "Hello World – $framework",
        style = MaterialTheme.typography.headlineMedium,
        fontWeight = FontWeight.Bold,
        textAlign = TextAlign.Center
    )
    Spacer(Modifier.height(8.dp))
    Text(text = STUDENT_NAME, style = MaterialTheme.typography.titleMedium)
    Text(text = "MSSV: $STUDENT_ID", style = MaterialTheme.typography.bodyLarge)
}

@Preview(showBackground = true)
@Composable
fun CounterPreview() {
    MaterialTheme {
        CounterScreen()
    }
}