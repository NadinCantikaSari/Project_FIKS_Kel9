package com.example.pertemuan3_tia

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.LinearLayout
import android.widget.ListView
import android.widget.TextView
import androidx.fragment.app.Fragment

 data class Facility(val name: String, val category: String, val location: String, val description: String)

class FacilityAdapter(private val ctx: android.content.Context, private val items: List<Facility>) : ArrayAdapter<Facility>(ctx, 0, items) {
    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val row = (convertView as? LinearLayout) ?: LinearLayout(ctx).apply {
            orientation = LinearLayout.VERTICAL; setPadding(18, 15, 18, 15); background = ctx.getDrawable(R.drawable.bg_lavender_card)
        }
        val item = getItem(position)!!
        row.removeAllViews()
        row.addView(TextView(ctx).apply { text = "📍  ${item.name}"; textSize = 16f; setTextColor(0xFF25212B.toInt()); setTypeface(null, 1) })
        row.addView(TextView(ctx).apply { text = "${item.category}  •  ${item.location}"; textSize = 12f; setTextColor(0xFF756B78.toInt()); setPadding(0, 5, 0, 0) })
        return row
    }
}

class FacilityFragment : Fragment() {
    private val facilities = listOf(
        Facility("Taman Kota Pekanbaru", "Taman", "Jl. Gajah Mada, Pekanbaru", "Ruang terbuka hijau untuk masyarakat."),
        Facility("Taman Alam Mayang", "Taman", "Jl. H. Imam Munandar, Pekanbaru", "Area rekreasi dan ruang terbuka."),
        Facility("Lapangan Padel", "Olahraga", "Jl. Riau, Pekanbaru", "Fasilitas olahraga masyarakat."),
        Facility("Masjid Raya An-Nur", "Tempat Ibadah", "Jl. Jend. Sudirman, Pekanbaru", "Tempat ibadah dan kegiatan masyarakat."),
        Facility("Perpustakaan Soeman HS", "Fasilitas Umum", "Jl. Jend. Sudirman, Pekanbaru", "Fasilitas literasi dan membaca."),
        Facility("Puskesmas Senapelan", "Kesehatan", "Kecamatan Senapelan, Pekanbaru", "Layanan kesehatan masyarakat."),
        Facility("Halte Trans Metro", "Transportasi", "Pekanbaru", "Sarana transportasi umum."),
        Facility("Lapangan Merdeka", "Olahraga", "Pekanbaru", "Ruang aktivitas dan olahraga masyarakat.")
    )
    override fun onCreateView(inflater: android.view.LayoutInflater, container: ViewGroup?, state: Bundle?): View {
        val ctx = requireContext()
        val root = LinearLayout(ctx).apply { orientation = LinearLayout.VERTICAL; setPadding(18, 18, 18, 8); setBackgroundColor(-1) }
        root.addView(TextView(ctx).apply { text = "Daftar Fasilitas"; textSize = 23f; setTextColor(0xFFA020F0.toInt()); setTypeface(null, 1) })
        root.addView(TextView(ctx).apply { text = "Pilih fasilitas untuk melihat informasi lengkap."; textSize = 13f; setTextColor(0xFF756B78.toInt()); setPadding(0, 4, 0, 12) })
        val list = ListView(ctx).apply { dividerHeight = 12; adapter = FacilityAdapter(ctx, facilities); clipToPadding = false }
        root.addView(list, LinearLayout.LayoutParams(-1, 0, 1f))
        list.setOnItemClickListener { _, _, position, _ ->
            val f = facilities[position]
            startActivity(Intent(ctx, DetailActivity::class.java).putExtra("facility_name", f.name)
                .putExtra("facility_location", f.location).putExtra("facility_description", f.description))
        }
        return root
    }
}
