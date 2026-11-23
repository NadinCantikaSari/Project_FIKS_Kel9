package com.example.pertemuan3_tia

import android.app.AlertDialog
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.ListView
import android.widget.ArrayAdapter
import android.widget.TextView
import android.widget.Button
import androidx.fragment.app.Fragment

class ProfileFragment : Fragment() {
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, state: Bundle?): View {
        val ctx = requireContext()
        val pref = ctx.getSharedPreferences("user_pref", 0)
        val root = LinearLayout(ctx).apply { orientation = LinearLayout.VERTICAL; setPadding(20, 20, 20, 12); setBackgroundColor(-1) }
        root.addView(TextView(ctx).apply { text = "Profil Pengguna"; textSize = 23f; setTextColor(0xFFA020F0.toInt()); setTypeface(null, 1) })
        root.addView(TextView(ctx).apply { text = "👤\n${pref.getString("username", "Pengguna")}\nPengguna Smart Public Facility"; textSize = 17f; gravity = 17; setTextColor(0xFF25212B.toInt()); setPadding(12, 18, 12, 18) })
        root.addView(TextView(ctx).apply { text = "Informasi Layanan"; textSize = 16f; setTextColor(0xFF25212B.toInt()); setTypeface(null, 1); setPadding(0, 8, 0, 6) })
        val data = listOf("Taman Kota", "Olahraga", "Tempat Ibadah", "Pendidikan", "Kesehatan", "Transportasi", "Kebersihan", "Laporan")
        val list = ListView(ctx).apply {
            adapter = ArrayAdapter(ctx, android.R.layout.simple_list_item_1, data)
            dividerHeight = 4
        }
        root.addView(list, LinearLayout.LayoutParams(-1, 0, 1f))
        root.addView(Button(ctx).apply { text = "Buka Informasi Smart City"; setOnClickListener { startActivity(Intent(ctx, WebViewActivity::class.java)) } })
        root.addView(Button(ctx).apply {
            text = "Logout"
            setOnClickListener {
                AlertDialog.Builder(ctx).setTitle("Logout").setMessage("Apakah kamu yakin ingin keluar?")
                    .setNegativeButton("Tidak", null)
                    .setPositiveButton("Ya") { _, _ ->
                        pref.edit().clear().apply()
                        val intent = Intent(ctx, LoginActivity::class.java).apply { flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK }
                        startActivity(intent)
                    }.show()
            }
        })
        return root
    }
}
