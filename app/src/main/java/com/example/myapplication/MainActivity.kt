package com.example.myapplication
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            Scaffold(
                modifier = Modifier.fillMaxSize()
            ) { innerPadding ->

                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                ) {
                    FirstComponent()
                }
            }
        }
    }
}

@Composable
fun FirstComponent() {

    Box(modifier = Modifier.fillMaxSize()) {

        Box(
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(16.dp)
                .width(100.dp)
                .height(100.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(Color.Red)
        )

        Box(
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(16.dp)
                .width(100.dp)
                .height(100.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(Color.Red)
        )

        Box(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(16.dp)
                .width(100.dp)
                .height(100.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(Color.Red)
        )

        Box(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp)
                .width(100.dp)
                .height(100.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(Color.Red)
        )

        Box(
            modifier = Modifier
                .align(Alignment.Center)
                .width(150.dp)
                .height(150.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(Color.Red)
        )
    }
}

@Preview(showSystemUi = true)
@Composable
fun PreviewFirstComponent() {
    FirstComponent()
}