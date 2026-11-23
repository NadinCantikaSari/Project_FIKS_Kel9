package com.example.pertemuan3_tia.Home

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.gridlayout.widget.GridLayout
import com.example.pertemuan3_tia.DetailActivity
import com.example.pertemuan3_tia.R
import com.example.pertemuan3_tia.facilitytabs.FacilityTabsActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.card.MaterialCardView
import com.google.android.material.chip.Chip
import com.google.android.material.chip.ChipGroup
import com.google.android.material.textfield.TextInputLayout
import com.google.android.material.textfield.TextInputEditText


class HomeFragment : Fragment() {
    private data class FacilityMenu(val title: String, val subtitle: String, val emoji: String, val category: String)
    private val menus = listOf(
        FacilityMenu("Taman", "Ruang terbuka hijau", "🌳", "Taman"),
        FacilityMenu("Olahraga", "Lapangan dan sarana", "🏃", "Olahraga"),
        FacilityMenu("Tempat Ibadah", "Sarana beribadah", "🕌", "Tempat Ibadah"),
        FacilityMenu("Perpustakaan", "Sarana literasi", "📚", "Fasilitas Umum"),
        FacilityMenu("Kesehatan", "Layanan kesehatan", "🏥", "Fasilitas Umum"),
        FacilityMenu("Fasilitas Umum", "Layanan masyarakat", "🏛️", "Fasilitas Umum")
    )
    private val purple = Color.rgb(160, 32, 240)
    private val facilities = listOf(
        Triple("Taman Kota Pekanbaru", "Jl. Gajah Mada, Pekanbaru", "Taman"),
        Triple("Taman Alam Mayang", "Jl. H. Imam Munandar, Pekanbaru", "Taman"),
        Triple("Lapangan Padel", "Jl. Riau, Pekanbaru", "Olahraga"),
        Triple("Masjid Raya An-Nur", "Jl. Jend. Sudirman, Pekanbaru", "Tempat Ibadah")
    )

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        val ctx = requireContext()
        val scroll = ScrollView(ctx)
        val root = LinearLayout(ctx).apply { orientation = LinearLayout.VERTICAL; setPadding(18, 12, 18, 28); setBackgroundColor(Color.WHITE) }
        scroll.addView(root)

        val header = LinearLayout(ctx).apply {
            orientation = LinearLayout.VERTICAL; setPadding(20, 22, 20, 28)
            setBackgroundResource(R.drawable.bg_header_wave)
        }
        header.addView(TextView(ctx).apply { text = "Smart Public Facility"; textSize = 23f; setTextColor(Color.WHITE); setTypeface(null, 1) })
        header.addView(TextView(ctx).apply { text = "Temukan fasilitas umum di Kota Pekanbaru"; textSize = 13f; setTextColor(Color.WHITE); setPadding(0, 6, 0, 8) })
        root.addView(header)

        val username = ctx.getSharedPreferences("user_pref", 0).getString("username", "Pengguna") ?: "Pengguna"
        root.addView(TextView(ctx).apply { text = "Halo, $username!"; textSize = 19f; setTextColor(Color.rgb(37, 33, 43)); setTypeface(null, 1); setPadding(2, 18, 2, 4) })
        root.addView(TextView(ctx).apply { text = "Cari informasi lokasi, fasilitas, dan kondisi layanan publik dengan mudah."; textSize = 13f; setTextColor(Color.DKGRAY) })

        val searchLayout = TextInputLayout(ctx).apply {
            hint = "Cari fasilitas umum"; boxBackgroundMode = TextInputLayout.BOX_BACKGROUND_OUTLINE
            setBoxCornerRadii(16f, 16f, 16f, 16f); setStartIconDrawable(android.R.drawable.ic_menu_search)
            layoutParams = LinearLayout.LayoutParams(-1, -2).apply { topMargin = dp(16) }
        }
        val searchInput = TextInputEditText(ctx).apply {
            setSingleLine(true)
        }
        searchLayout.addView(searchInput)
        root.addView(searchLayout)

        root.addView(section("Kategori Fasilitas"))
        val chips = ChipGroup(ctx).apply { isSingleSelection = true; isSelectionRequired = false; chipSpacingHorizontal = dp(5) }
        val chipMap = linkedMapOf("Semua" to null, "Taman" to "Taman", "Olahraga" to "Olahraga", "Ibadah" to "Tempat Ibadah", "Umum" to "Fasilitas Umum")
        chipMap.forEach { (label, _) ->
            chips.addView(Chip(ctx).apply { text = label; isCheckable = true; isChecked = label == "Semua" })
        }
        root.addView(chips)

        root.addView(section("Jelajahi Fasilitas"))
        val grid = GridLayout(ctx).apply { columnCount = 3; useDefaultMargins = true }
        val menuCards = mutableListOf<Pair<View, FacilityMenu>>()
        menus.forEach { item ->
            val card = MaterialCardView(ctx).apply {
                radius = dp(16).toFloat(); cardElevation = dp(2).toFloat(); setCardBackgroundColor(Color.rgb(249, 244, 252))
                strokeWidth = dp(1); strokeColor = Color.rgb(235, 207, 255)
                val content = LinearLayout(ctx).apply { orientation = LinearLayout.VERTICAL; gravity = Gravity.CENTER; setPadding(8, 12, 8, 12) }
                content.addView(TextView(ctx).apply { text = item.emoji; textSize = 27f; gravity = Gravity.CENTER })
                content.addView(TextView(ctx).apply { text = item.title; textSize = 13f; setTextColor(purple); setTypeface(null, 1); gravity = Gravity.CENTER; setPadding(0, 4, 0, 2) })
                content.addView(TextView(ctx).apply { text = item.subtitle; textSize = 10f; setTextColor(Color.DKGRAY); gravity = Gravity.CENTER })
                addView(content)
            }
            val params = GridLayout.LayoutParams().apply { width = 0; height = dp(104); columnSpec = GridLayout.spec(GridLayout.UNDEFINED, 1f); setMargins(dp(4), dp(4), dp(4), dp(4)) }
            grid.addView(card, params)
            menuCards.add(card to item)
            card.setOnClickListener { openFacilities(item.category) }
        }
        root.addView(grid)
        root.addView(MaterialButton(ctx).apply {
            text = "Lihat Semua Fasilitas"
            cornerRadius = dp(18)
            layoutParams = LinearLayout.LayoutParams(-1, -2).apply { topMargin = dp(12) }
            setOnClickListener {
                val intent = Intent(
                    requireContext(),
                    FacilityTabsActivity::class.java
                )
                startActivity(intent)
            }
        })

        root.addView(section("Rekomendasi Fasilitas"))
        val recommendations = LinearLayout(ctx).apply { orientation = LinearLayout.VERTICAL }
        facilities.forEach { (name, location, category) ->
            val card = MaterialCardView(ctx).apply {
                radius = dp(15).toFloat(); cardElevation = dp(1).toFloat(); setCardBackgroundColor(Color.rgb(247, 243, 248))
                val text = TextView(ctx).apply { this.text = "📍  $name\n$location"; textSize = 14f; setTextColor(Color.rgb(37,33,43)); setPadding(dp(14), dp(14), dp(14), dp(14)) }
                addView(text)
                setOnClickListener { openDetail(name, location, "Fasilitas umum kategori $category yang dapat dimanfaatkan masyarakat.") }
            }
            recommendations.addView(card, LinearLayout.LayoutParams(-1, -2).apply { bottomMargin = dp(9) })
        }
        root.addView(recommendations)

        chips.setOnCheckedStateChangeListener { group, checkedIds ->
            val selected = checkedIds.firstOrNull()?.let { group.findViewById<Chip>(it)?.text?.toString() } ?: "Semua"
            val category = chipMap[selected]
            menuCards.forEach { (view, item) -> view.visibility = if (category == null || item.category == category) View.VISIBLE else View.GONE }
        }
        searchInput.addTextChangedListener(object : android.text.TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) = Unit
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                val query = s?.toString()?.trim().orEmpty()
                menuCards.forEach { (view, item) -> view.visibility = if (query.isEmpty() || item.title.contains(query, true) || item.subtitle.contains(query, true)) View.VISIBLE else View.GONE }
            }
            override fun afterTextChanged(s: android.text.Editable?) = Unit
        })
        return scroll
    }

    private fun openFacilities(category: String) {
        val intent = Intent(requireContext(), DetailActivity::class.java)
        val item = facilities.firstOrNull { it.third == category } ?: facilities.first()
        intent.putExtra("facility_name", item.first).putExtra("facility_location", item.second)
            .putExtra("facility_description", "Daftar fasilitas kategori $category. Buka tab Fasilitas untuk melihat seluruh data.")
        startActivity(intent)
    }
    private fun openDetail(name: String, location: String, description: String) {
        startActivity(Intent(requireContext(), DetailActivity::class.java).putExtra("facility_name", name)
            .putExtra("facility_location", location).putExtra("facility_description", description))
    }
    private fun section(text: String) = TextView(requireContext()).apply {
        this.text = text; textSize = 17f; setTextColor(Color.rgb(37, 33, 43)); setTypeface(null, 1); setPadding(2, dp(18), 2, dp(8))
    }
    private fun dp(value: Int) = (value * resources.displayMetrics.density).toInt()
}
