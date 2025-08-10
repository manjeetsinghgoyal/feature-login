package com.sahaj.myapplication

import android.os.Bundle
import android.view.Surface
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.wear.compose.material.MaterialTheme
import com.example.feature_login.src.LoginScreen
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        LoginScreen(
            onLoginSuccess = {
                Toast.makeText(this@MainActivity, "Login Successful!", Toast.LENGTH_SHORT).show()
            }
        )
    }
}
