package com.example.jetpackcompose
/*
    * Nama     : Rayhadhika
    * NIM      : 10122905
    * Kelas    : IF-13k
    * */
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jetpackcompose.data.QuoteRepository
import com.example.jetpackcompose.ui.theme.JetpackComposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            JetpackComposeTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    QuoteScreen()
                }
            }
        }
    }
}

@Composable
fun QuoteScreen() {
    val quotes = QuoteRepository.getQuotes()
    var currentIndex by remember { mutableStateOf(0) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFAF3E0))
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "\"${quotes[currentIndex].text}\"",
            fontSize = 20.sp,
            fontWeight = FontWeight.Medium,
            color = Color(0xFF333333)
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "- ${quotes[currentIndex].author}",
            fontSize = 16.sp,
            color = Color(0xFF555555)
        )
        Spacer(modifier = Modifier.height(32.dp))
        Button(
            onClick = {
                currentIndex = (quotes.indices).random()
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFFF8C42),
                contentColor = Color.White
            )
        ) {
            Text("Next Quote")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun QuoteScreenPreview() {
    JetpackComposeTheme {
        QuoteScreen()
    }
}