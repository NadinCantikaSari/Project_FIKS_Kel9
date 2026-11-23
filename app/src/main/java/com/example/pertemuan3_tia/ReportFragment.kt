package com.example.pertemuan3_tia

import android.os.Bundle
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.ImageView
import android.net.Uri
import android.widget.ScrollView
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.activity.result.contract.ActivityResultContracts
import androidx.lifecycle.lifecycleScope
import com.google.android.material.textfield.TextInputLayout
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class ReportFragment : Fragment() {

    private var selectedPhotoUri: Uri? = null
    private lateinit var photoButton: Button
    private lateinit var photoPreview: ImageView

    private val imagePicker =
        registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
            selectedPhotoUri = uri

            if (::photoButton.isInitialized) {
                photoButton.text =
                    if (uri != null) "Foto berhasil dipilih ✓"
                    else "Unggah Foto (opsional)"
            }

            if (::photoPreview.isInitialized) {
                photoPreview.visibility =
                    if (uri == null) View.GONE else View.VISIBLE

                if (uri != null) {
                    photoPreview.setImageURI(uri)
                }
            }
        }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        state: Bundle?
    ): View {

        val ctx = requireContext()
        val scroll = ScrollView(ctx)

        val root = LinearLayout(ctx).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(20, 20, 20, 24)
            setBackgroundColor(-1)
        }

        scroll.addView(root)

        root.addView(TextView(ctx).apply {
            text = "Laporkan Masalah"
            textSize = 23f
            setTextColor(0xFFA020F0.toInt())
            setTypeface(null, 1)
        })

        root.addView(TextView(ctx).apply {
            text = "Bantu menjaga fasilitas publik tetap nyaman."
            textSize = 13f
            setTextColor(0xFF756B78.toInt())
            setPadding(0, 4, 0, 16)
        })

        root.addView(TextView(ctx).apply {
            text = "Jenis Kerusakan"
            textSize = 14f
            setTextColor(0xFF25212B.toInt())
        })

        val spinner = Spinner(ctx)

        val types = listOf(
            "Pilih Jenis Kerusakan",
            "Lampu rusak",
            "Jalan rusak",
            "Sampah berserakan",
            "Bangku rusak",
            "Fasilitas rusak",
            "Lainnya"
        )

        spinner.adapter = ArrayAdapter(
            ctx,
            android.R.layout.simple_spinner_dropdown_item,
            types
        )

        root.addView(spinner)

        fun input(
            hintText: String,
            multiline: Boolean = false
        ): EditText {

            val box = TextInputLayout(ctx).apply {
                hint = hintText
                boxBackgroundMode =
                    TextInputLayout.BOX_BACKGROUND_OUTLINE

                setBoxCornerRadii(14f, 14f, 14f, 14f)

                layoutParams = LinearLayout.LayoutParams(
                    -1,
                    -2
                ).apply {
                    topMargin = 12
                }
            }

            val edit = EditText(ctx).apply {
                hint = null

                if (multiline) {
                    minLines = 3
                    gravity = Gravity.TOP
                }
            }

            box.addView(edit)
            root.addView(box)

            return edit
        }

        val description = input("Deskripsi Masalah", true)
        val location = input("Lokasi Fasilitas")

        photoButton = Button(ctx).apply {
            text = "Unggah Foto (opsional)"

            setOnClickListener {
                imagePicker.launch("image/*")
            }
        }

        root.addView(photoButton)

        photoPreview = ImageView(ctx).apply {
            visibility = View.GONE
            adjustViewBounds = true
            maxHeight =
                (180 * resources.displayMetrics.density).toInt()
            scaleType = ImageView.ScaleType.CENTER_CROP
        }

        root.addView(
            photoPreview,
            LinearLayout.LayoutParams(-1, -2).apply {
                topMargin = 8
            }
        )

        root.addView(Button(ctx).apply {

            text = "Kirim Laporan"

            setOnClickListener {

                val desc = description.text.toString().trim()
                val loc = location.text.toString().trim()

                if (
                    spinner.selectedItemPosition == 0 ||
                    desc.isBlank() ||
                    loc.isBlank()
                ) {

                    Toast.makeText(
                        ctx,
                        "Lengkapi jenis kerusakan, deskripsi, dan lokasi.",
                        Toast.LENGTH_SHORT
                    ).show()

                } else {

                    val date = SimpleDateFormat(
                        "dd MMM yyyy - HH:mm",
                        Locale("id", "ID")
                    ).format(Date())

                    val report = ReportEntity(
                        type = spinner.selectedItem.toString(),
                        description = desc,
                        location = loc,
                        date = date,
                        status = "Diproses",
                        photoUri = selectedPhotoUri?.toString()
                    )

                    viewLifecycleOwner.lifecycleScope.launch {
                        try {
                            ReportRepository.add(ctx, report)

                            Toast.makeText(
                                ctx,
                                "Laporan berhasil disimpan.",
                                Toast.LENGTH_LONG
                            ).show()

                            spinner.setSelection(0)
                            description.setText("")
                            location.setText("")
                            selectedPhotoUri = null

                            photoButton.text =
                                "Unggah Foto (opsional)"

                            photoPreview.setImageDrawable(null)
                            photoPreview.visibility = View.GONE

                        } catch (e: Exception) {

                            Toast.makeText(
                                ctx,
                                "Gagal menyimpan laporan: ${e.message}",
                                Toast.LENGTH_LONG
                            ).show()
                        }
                    }
                }
            }
        })

        return scroll
    }
}
