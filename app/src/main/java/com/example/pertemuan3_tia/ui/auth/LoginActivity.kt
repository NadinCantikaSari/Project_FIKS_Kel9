package com.example.pertemuan3_tia.ui.auth

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.pertemuan3_tia.databinding.ActivityLoginBinding
import com.example.pertemuan3_tia.ui.main.MainActivity
import com.example.pertemuan3_tia.utils.SessionManager
import com.google.android.material.dialog.MaterialAlertDialogBuilder

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding
    private lateinit var sessionManager: SessionManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val initialBottom = binding.main.paddingBottom
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { view, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            val ime = insets.getInsets(WindowInsetsCompat.Type.ime())
            view.setPadding(
                systemBars.left,
                systemBars.top,
                systemBars.right,
                initialBottom + maxOf(systemBars.bottom, ime.bottom)
            )
            insets
        }

        sessionManager = SessionManager(this)

        binding.btnLogin.setOnClickListener {
            val username = binding.edrUser.text?.toString()?.trim().orEmpty()
            val password = binding.edtPassword.text?.toString().orEmpty()

            if (username.isBlank() || password.isBlank()) {
                binding.edrUser.error = if (username.isBlank()) "Username wajib diisi" else null
                binding.edtPassword.error = if (password.isBlank()) "Password wajib diisi" else null
                return@setOnClickListener
            }

            val selectedRole = if (binding.rbAdmin.isChecked) {
                SessionManager.ROLE_ADMIN
            } else {
                SessionManager.ROLE_USER
            }

            if (selectedRole == SessionManager.ROLE_ADMIN) {
                if (username == "admin" && password == "admin123") {
                    loginAndProceed("Pengelola Kota (Admin)", SessionManager.ROLE_ADMIN)
                } else {
                    MaterialAlertDialogBuilder(this)
                        .setTitle("Login Admin Gagal")
                        .setMessage("Untuk masuk sebagai Pengelola (ADMIN), gunakan username 'admin' dan password 'admin123'.")
                        .setPositiveButton("Coba Lagi", null)
                        .show()
                }
            } else {
                if (username == password) {
                    loginAndProceed(username, SessionManager.ROLE_USER)
                } else {
                    MaterialAlertDialogBuilder(this)
                        .setTitle("Login Gagal")
                        .setMessage("Username dan password tidak sesuai. Untuk akun Warga, gunakan username dan password yang sama.")
                        .setPositiveButton("Coba Lagi", null)
                        .show()
                }
            }
        }
    }

    private fun loginAndProceed(userName: String, role: String) {
        sessionManager.saveSession(userName, role)
        startActivity(Intent(this, MainActivity::class.java))
        finish()
    }
}
