package com.example.pertemuan3_tia

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.LinearLayout
import android.widget.ListView
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import kotlinx.coroutines.launch

class HistoryFragment : Fragment() {

    private lateinit var reportList: ListView
    private lateinit var reportAdapter: ArrayAdapter<Pair<String, String>>

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        state: Bundle?
    ): View {

        val ctx = requireContext()

        val root = LinearLayout(ctx).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(18, 20, 18, 12)
            setBackgroundColor(-1)
        }

        root.addView(TextView(ctx).apply {
            text = "Riwayat Laporan"
            textSize = 23f
            setTextColor(0xFFA020F0.toInt())
            setTypeface(null, 1)
        })

        root.addView(TextView(ctx).apply {
            text = "Pantau laporan fasilitas yang pernah dikirim."
            textSize = 13f
            setTextColor(0xFF756B78.toInt())
            setPadding(0, 4, 0, 12)
        })

        reportAdapter = object : ArrayAdapter<Pair<String, String>>(
            ctx,
            android.R.layout.simple_list_item_2,
            android.R.id.text1,
            mutableListOf()
        ) {
            override fun getView(
                position: Int,
                convertView: View?,
                parent: ViewGroup
            ): View {

                val view = super.getView(position, convertView, parent)
                val item = getItem(position)

                view.findViewById<TextView>(android.R.id.text1).text =
                    item?.first ?: ""

                view.findViewById<TextView>(android.R.id.text2).text =
                    item?.second ?: ""

                return view
            }
        }

        reportList = ListView(ctx).apply {
            adapter = reportAdapter
            dividerHeight = 8
        }

        root.addView(
            reportList,
            LinearLayout.LayoutParams(-1, 0, 1f)
        )

        return root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {

                ReportRepository.all(requireContext()).collect { reports ->

                    reportAdapter.clear()

                    if (reports.isEmpty()) {
                        reportAdapter.add(
                            "Belum ada laporan" to
                                    "Laporan yang kamu kirim akan muncul di sini."
                        )
                    } else {
                        val rows = reports.map { report ->
                            report.type to
                                    "${report.date} • ${report.location} • ${report.status}"
                        }

                        reportAdapter.addAll(rows)
                    }

                    reportAdapter.notifyDataSetChanged()
                }
            }
        }
    }
}
