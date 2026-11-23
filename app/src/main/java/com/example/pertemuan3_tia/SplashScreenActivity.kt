package com.example.pertemuan3_tia

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import com.example.pertemuan3_tia.databinding.ActivitySplashScreenBinding

class SplashScreenActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val binding = ActivitySplashScreenBinding.inflate(layoutInflater)
        setContentView(binding.root)
        lifecycleScope.launch {
            delay(1500)
            val loggedIn = getSharedPreferences("user_pref", MODE_PRIVATE).getBoolean("isLogin", false)
            startActivity(Intent(this@SplashScreenActivity, if (loggedIn) MainActivity::class.java else LoginActivity::class.java))
            finish()
        }
    }
}
