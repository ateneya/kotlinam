package com.example.veeglazahzakatsiyal

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.veeglazahzakatsiyal.ui.theme.PrimaryPurple
import com.example.veeglazahzakatsiyal.ui.theme.DarkGray
import com.example.veeglazahzakatsiyal.ui.theme.LightGray
import com.example.veeglazahzakatsiyal.ui.theme.VEEGLAZAHZAKATSIYALTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            VEEGLAZAHZAKATSIYALTheme {
                BusinessCard()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BusinessCard() {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Image(
                painter = painterResource(id = R.drawable.logo),
                contentDescription = "Логотип",
                modifier = Modifier
                    .padding(8.dp)
                    .size(120.dp)
                    .clip(CircleShape)
                    .background(PrimaryPurple),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "Джураев Орзубек",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = DarkGray
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Плохой developer",
                fontSize = 18.sp,
                color = LightGray
            )

            Spacer(modifier = Modifier.height(32.dp))

            ContactInfo()
        }
    }
}

@Composable
fun ContactInfo() {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        ContactRow(
            icon = android.R.drawable.ic_dialog_email,
            text = "ateneya@outlook.com",
            contentDescription = "Email"
        )

        ContactRow(
            icon = android.R.drawable.ic_menu_call,
            text = "+7 (999) 99-99-99",
            contentDescription = "Телефон"
        )

        ContactRow(
            icon = android.R.drawable.ic_dialog_info,
            text = "@kurumimybeloved",
            contentDescription = "Telegram"
        )
    }
}

@Composable
fun ContactRow(icon: Int, text: String, contentDescription: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Icon(
            painter = painterResource(id = icon),
            contentDescription = contentDescription,
            tint = PrimaryPurple,
            modifier = Modifier.size(24.dp)
        )
        Text(
            text = text,
            fontSize = 16.sp,
            color = DarkGray
        )
    }
}

@Preview(showBackground = true)
@Composable
fun BusinessCardPreview() {
    VEEGLAZAHZAKATSIYALTheme {
        BusinessCard()
    }
}
