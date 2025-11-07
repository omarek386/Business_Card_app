package com.example.business_card_app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.ColorMatrix
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.business_card_app.ui.theme.Business_Card_appTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Business_Card_appTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                BusinessCardApp()
                }
            }
        }
    }
}

@Composable
fun BusinessCardApp(modifier: Modifier = Modifier) {
    Column(verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxSize()
       ) {
        Spacer(modifier = Modifier.weight(1f))
        NameCard(name = "Omar Khalifa", jopTitle = "Software Engineer")
        Spacer(modifier = Modifier.weight(1f))
        InfoCard()
        Spacer(modifier.height(40.dp))
    }
}

@Composable
fun NameCard(name: String,jopTitle: String, modifier: Modifier = Modifier) {
    val logoImage = painterResource(R.drawable.android_logo)
    Column(verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {
        Image(
            painter = logoImage,
            contentDescription = null,

            modifier = Modifier
                .width(100.dp)
                .height(100.dp).background(Color(0xFF182C35))
                .padding(all = 8.dp)
        )
        Text(
            text = name,
            fontSize = 24.sp,
            modifier = Modifier.padding(vertical = 8.dp)
        )
        Text(
            text = jopTitle,
            fontSize = 16.sp,
            color = Color(0xFF3B6C54),
            modifier = Modifier.padding(bottom = 8.dp)
        )

    }
}

@Composable
fun InfoCard( modifier: Modifier = Modifier) {
    Column() {
        ContentRow(Icons.Default.Phone, "+20 155 055 9761")
        ContentRow(Icons.Filled.Share, "omarek386")
        ContentRow(Icons.Default.Email, "eng@omarkhalifa.engineer")
    }
}

@Composable
fun ContentRow(icon: ImageVector,content: String, modifier: Modifier = Modifier) {

        Row (modifier = modifier) {
            Icon(imageVector = icon, contentDescription = null, tint = Color(0xFF3B6C54))
            Spacer(
                modifier = Modifier.width( 8.dp)
            )
            Text(
                text = content,
                color = Color(0xFF3B6C54),
                modifier = Modifier.padding(bottom = 8.dp)
            )
        }

}


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Business_Card_appTheme {
        BusinessCardApp(modifier = Modifier)
    }
}