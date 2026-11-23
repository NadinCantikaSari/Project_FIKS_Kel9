package com.example.pertemuan3_tia.facilitytabs

import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.card.MaterialCardView

data class FacilityItem(
    val name: String,
    val location: String,
    val category: String,
    val emoji: String
)

class FacilityListFragment : Fragment() {

    private val facilityList = listOf(
        FacilityItem(
            "Taman Kota Pekanbaru",
            "Jl. Gajah Mada, Pekanbaru",
            "Taman",
            "🌳"
        ),
        FacilityItem(
            "Taman Alam Mayang",
            "Jl. H. Imam Munandar, Pekanbaru",
            "Taman",
            "🌲"
        ),
        FacilityItem(
            "Lapangan Padel",
            "Jl. Riau, Pekanbaru",
            "Olahraga",
            "🏃"
        ),
        FacilityItem(
            "Masjid Raya An-Nur",
            "Jl. Jend. Sudirman, Pekanbaru",
            "Tempat Ibadah",
            "🕌"
        ),
        FacilityItem(
            "Perpustakaan Umum",
            "Kota Pekanbaru",
            "Pendidikan",
            "📚"
        ),
        FacilityItem(
            "Fasilitas Kesehatan",
            "Kota Pekanbaru",
            "Kesehatan",
            "🏥"
        )
    )

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        val context = requireContext()

        val root = LinearLayout(context).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(16), dp(12), dp(16), dp(12))
            setBackgroundColor(Color.WHITE)
        }

        val title = TextView(context).apply {
            text = "Daftar Fasilitas Umum Pekanbaru"
            textSize = 17f
            setTextColor(Color.rgb(45, 35, 55))
            setTypeface(null, android.graphics.Typeface.BOLD)
            setPadding(0, dp(8), 0, dp(6))
        }

        val subtitle = TextView(context).apply {
            text = "Temukan berbagai fasilitas umum di sekitar Kota Pekanbaru."
            textSize = 13f
            setTextColor(Color.DKGRAY)
            setPadding(0, 0, 0, dp(12))
        }

        val recyclerView = RecyclerView(context).apply {
            layoutManager = LinearLayoutManager(context)

            adapter = FacilityAdapter(facilityList) { selectedItem ->
                Toast.makeText(
                    requireContext(),
                    "Anda memilih ${selectedItem.name}",
                    Toast.LENGTH_SHORT
                ).show()
            }

            setPadding(0, dp(4), 0, dp(12))
            clipToPadding = false
            isNestedScrollingEnabled = true
        }

        root.addView(title)
        root.addView(subtitle)

        root.addView(
            recyclerView,
            LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                0,
                1f
            )
        )

        return root
    }

    private fun dp(value: Int): Int {
        return (value * resources.displayMetrics.density).toInt()
    }
}

private class FacilityAdapter(
    private val items: List<FacilityItem>,
    private val onItemClick: (FacilityItem) -> Unit
) : RecyclerView.Adapter<FacilityAdapter.FacilityViewHolder>() {

    class FacilityViewHolder(
        val card: MaterialCardView
    ) : RecyclerView.ViewHolder(card)

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): FacilityViewHolder {

        val context = parent.context

        val card = MaterialCardView(context).apply {
            radius = dp(15).toFloat()
            cardElevation = dp(2).toFloat()
            strokeWidth = dp(1)
            strokeColor = Color.rgb(230, 205, 245)
            setCardBackgroundColor(Color.rgb(250, 246, 252))
            useCompatPadding = true
            isClickable = true
            isFocusable = true
        }

        val content = LinearLayout(context).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(16), dp(14), dp(16), dp(14))
        }

        val name = TextView(context).apply {
            textSize = 16f
            setTextColor(Color.rgb(120, 30, 180))
            setTypeface(null, android.graphics.Typeface.BOLD)
        }

        val category = TextView(context).apply {
            textSize = 12f
            setTextColor(Color.DKGRAY)
            setPadding(0, dp(5), 0, dp(4))
        }

        val location = TextView(context).apply {
            textSize = 13f
            setTextColor(Color.DKGRAY)
        }

        content.addView(name)
        content.addView(category)
        content.addView(location)

        card.addView(content)

        card.tag = listOf(name, category, location)

        card.layoutParams = RecyclerView.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.WRAP_CONTENT
        ).apply {
            bottomMargin = dp(10)
        }

        return FacilityViewHolder(card)
    }

    override fun onBindViewHolder(
        holder: FacilityViewHolder,
        position: Int
    ) {

        val item = items[position]

        val views = holder.card.tag as List<TextView>

        views[0].text = "${item.emoji}  ${item.name}"
        views[1].text = "Kategori: ${item.category}"
        views[2].text = "📍 ${item.location}"

        holder.card.setOnClickListener {
            onItemClick(item)
        }
    }

    override fun getItemCount(): Int = items.size

    private fun dp(value: Int): Int {
        return (value * android.content.res.Resources
            .getSystem().displayMetrics.density).toInt()
    }
}
