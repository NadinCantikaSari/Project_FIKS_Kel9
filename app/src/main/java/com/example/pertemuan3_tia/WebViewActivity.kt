package com.example.pertemuan3_tia

import android.os.Bundle
import android.webkit.WebViewClient
import androidx.appcompat.app.AppCompatActivity
import com.example.pertemuan3_tia.databinding.ActivityWebViewBinding

class WebViewActivity : AppCompatActivity() {
    private lateinit var binding: ActivityWebViewBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityWebViewBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setSupportActionBar(binding.toolbar)
        supportActionBar?.title = "Informasi Smart City"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        binding.toolbar.setNavigationOnClickListener { finish() }
        binding.btnWebView.webViewClient = WebViewClient()
        binding.btnWebView.settings.javaScriptEnabled = true
        binding.btnWebView.loadUrl("https://pekanbaru.go.id/")
    }
    override fun onBackPressed() { if (binding.btnWebView.canGoBack()) binding.btnWebView.goBack() else super.onBackPressed() }
}
