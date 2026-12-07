package com.example.greetingcard

import com.example.greetingcard.R
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.tooling.preview.Preview // Added import for Preview

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Surface(
                modifier = Modifier.fillMaxSize(),
                color = MaterialTheme.colorScheme.background
            ) {
                GreetingCardApp()
            }
        }
    }
}

@Composable
fun GreetingCardApp() {
    // State to track the current image/text index
    var currentIndex by remember { mutableStateOf(0) }

    // Data lists for images and corresponding greeting texts
    val images: List<Int> = listOf(
        R.drawable.image1,
        R.drawable.image2,
        R.drawable.image3,
        R.drawable.image4
    )

    val texts = listOf(
        "M1 - Kotobian Tadau Tagazo do Kaamatan",
        "M2 - Happy Harvest Festival",
        "M3 - Selamat Menyambut Pesta Kaamatan",
        "M4 - 丰收节快乐"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Image Composable
        Image(
            painter = painterResource(id = images[currentIndex]),
            contentDescription = "Kaamatan Image",
            modifier = Modifier
                .size(300.dp)
                .padding(16.dp)
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Text Composable
        Text(
            text = texts[currentIndex],
            fontSize = 24.sp,
            modifier = Modifier.padding(16.dp)
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Buttons Row
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Button(onClick = {
                currentIndex = if (currentIndex == 0) images.size - 1 else currentIndex - 1
            }) {
                Text(
                    text = "Previous",
                    fontSize = 18.sp // Set your desired size here
                )
            }

            Button(onClick = {
                currentIndex = (currentIndex + 1) % images.size
            }) {
                Text(
                    text = "Next",
                    fontSize = 18.sp // Set your desired size here
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingCardPreview() {
    GreetingCardApp()
}
