package com.example.pertemuan3_tia

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.example.pertemuan3_tia.databinding.ActivityLoginBinding

class LoginActivity : AppCompatActivity() {
    private lateinit var binding: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnLogin.setOnClickListener {
            val username = binding.edrUser.text?.toString()?.trim().orEmpty()
            val password = binding.edtPassword.text?.toString().orEmpty()
            if (username.isBlank() || password.isBlank()) {
                binding.edrUser.error = if (username.isBlank()) "Username wajib diisi" else null
                binding.edtPassword.error = if (password.isBlank()) "Password wajib diisi" else null
                return@setOnClickListener
            }
            // Autentikasi demonstrasi praktikum: username dan password harus sama.
            if (username == password) {
                getSharedPreferences("user_pref", MODE_PRIVATE).edit()
                    .putBoolean("isLogin", true).putString("username", username).apply()
                startActivity(Intent(this, MainActivity::class.java))
                finish()
            } else {
                AlertDialog.Builder(this).setTitle("Login Gagal")
                    .setMessage("Username dan password tidak sesuai. Untuk demo, gunakan nilai yang sama.")
                    .setPositiveButton("Coba Lagi", null).show()
            }
        }
    }
}
