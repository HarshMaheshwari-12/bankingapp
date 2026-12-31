package com.bankingapp

import android.os.Bundle
import android.animation.Animator
import android.animation.AnimatorListenerAdapter
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.bankingapp.ui.BankingApp
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    val splashScreen = installSplashScreen()
    splashScreen.setOnExitAnimationListener { provider ->
      provider.view.animate()
        .setDuration(250)
        .alpha(0f)
        .setListener(object : AnimatorListenerAdapter() {
          override fun onAnimationEnd(animation: Animator) {
            provider.remove()
          }
        })
        .start()
    }
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent {
      BankingApp()
    }
  }
}
