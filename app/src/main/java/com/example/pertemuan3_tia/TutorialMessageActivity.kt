package com.example.pertemuan3_tia

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.pertemuan3_tia.Message.tutorial.TutorialFragmentAdapter
import com.example.pertemuan3_tia.databinding.ActivityTutorialBinding

class TutorialMessageActivity : AppCompatActivity() {
    private lateinit var binding: ActivityTutorialBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityTutorialBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.viewPagerTutorial.adapter = TutorialFragmentAdapter(this)
        binding.dotsIndicator.attachTo(binding.viewPagerTutorial)
        binding.btnTutupTutorial.setOnClickListener { finish() }
    }
}
