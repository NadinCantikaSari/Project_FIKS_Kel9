package com.example.pertemuan3_tia.ui.profile

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.example.pertemuan3_tia.R
import com.example.pertemuan3_tia.data.repository.ReportRepository
import com.example.pertemuan3_tia.databinding.FragmentProfileBinding
import com.example.pertemuan3_tia.ui.auth.LoginActivity
import com.example.pertemuan3_tia.ui.facility.WebViewActivity
import com.example.pertemuan3_tia.ui.main.MainActivity
import com.example.pertemuan3_tia.ui.tutorial.TutorialMessageActivity
import com.example.pertemuan3_tia.utils.SessionManager
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import kotlinx.coroutines.launch

class ProfileFragment : Fragment() {

    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val ctx = requireContext()
        val session = SessionManager(ctx)
        val role = session.getUserRole()

        binding.txtProfileName.text = session.getUserName()
        binding.txtRoleBadge.text = role
        binding.txtProfileSubtitle.text = if (session.isAdmin()) {
            "Pengelola Fasilitas Publik Kota Pekanbaru"
        } else {
            "Warga Smart Public Facility Pekanbaru"
        }
        binding.cardRoleBadge.setCardBackgroundColor(
            ctx.getColor(if (session.isAdmin()) R.color.purple_dark else R.color.purple_primary)
        )

        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                ReportRepository.all(ctx).collect { reports ->
                    binding.txtTotalReports.text = reports.size.toString()
                    binding.txtResolvedReports.text =
                        reports.count { it.status == "Selesai" }.toString()
                }
            }
        }

        binding.btnFasilitasOnline.setOnClickListener {
            (activity as? MainActivity)?.openFasilitasOnline()
        }

        binding.btnSmartCityWeb.setOnClickListener {
            startActivity(Intent(ctx, WebViewActivity::class.java))
        }

        binding.btnTutorialProfile.setOnClickListener {
            startActivity(Intent(ctx, TutorialMessageActivity::class.java))
        }

        binding.btnLogout.setOnClickListener {
            MaterialAlertDialogBuilder(ctx)
                .setTitle("Keluar Akun")
                .setMessage("Apakah kamu yakin ingin keluar dari akun ${session.getUserName()}?")
                .setNegativeButton("Batal", null)
                .setPositiveButton("Ya, Keluar") { _, _ ->
                    session.clearSession()
                    val intent = Intent(ctx, LoginActivity::class.java).apply {
                        flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                    }
                    startActivity(intent)
                }
                .show()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
