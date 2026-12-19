package com.example.pertemuan3_tia.data.model

import com.example.pertemuan3_tia.R
import com.example.pertemuan3_tia.data.entity.FacilityEntity

object FacilityDataProvider {

    val defaultFacilities: List<FacilityModel> = listOf(
        FacilityModel(
            id = 1,
            name = "Taman Kota Pekanbaru",
            category = "Taman",
            location = "Jl. Gajah Mada, Pekanbaru",
            operationalHours = "06.00 - 21.00 WIB",
            status = "Aktif",
            description = "Ruang terbuka hijau di pusat kota Pekanbaru dengan area jogging, tempat duduk, dan taman bermain anak."
        ),
        FacilityModel(
            id = 2,
            name = "Taman Alam Mayang",
            category = "Taman",
            location = "Jl. H. Imam Munandar, Pekanbaru",
            operationalHours = "07.00 - 18.00 WIB",
            status = "Aktif",
            description = "Area rekreasi keluarga bernuansa alam dengan danau buatan, gazebo, dan wahana luar ruang."
        ),
        FacilityModel(
            id = 3,
            name = "Perpustakaan Soeman HS",
            category = "Perpustakaan",
            location = "Jl. Jend. Sudirman No. 462, Pekanbaru",
            operationalHours = "08.00 - 16.30 WIB",
            status = "Aktif",
            description = "Perpustakaan daerah Provinsi Riau dengan arsitektur ikonik, ruang baca modern, akses Wi-Fi, dan koleksi buku lengkap."
        ),
        FacilityModel(
            id = 4,
            name = "Puskesmas Senapelan",
            category = "Kesehatan",
            location = "Jl. Teratai, Kec. Senapelan, Pekanbaru",
            operationalHours = "07.30 - 14.30 WIB",
            status = "Aktif",
            description = "Fasilitas layanan kesehatan tingkat pertama untuk pemeriksaan umum, KIA, imunisasi, dan layanan darurat ringan."
        ),
        FacilityModel(
            id = 5,
            name = "RSUD Arifin Achmad",
            category = "Kesehatan",
            location = "Jl. Diponegoro No. 2, Pekanbaru",
            operationalHours = "24 Jam",
            status = "Aktif",
            description = "Rumah sakit rujukan utama di Provinsi Riau dengan layanan IGD 24 jam, poliklinik spesialis, dan rawat inap."
        ),
        FacilityModel(
            id = 6,
            name = "Halte Trans Metro Pekanbaru",
            category = "Transportasi",
            location = "Koridor Jl. Jend. Sudirman, Pekanbaru",
            operationalHours = "06.00 - 20.00 WIB",
            status = "Aktif",
            description = "Sarana transportasi bus kota terpadu yang melayani berbagai koridor utama di Kota Pekanbaru."
        ),
        FacilityModel(
            id = 7,
            name = "Terminal Bandar Raya Payung Sekaki",
            category = "Transportasi",
            location = "Jl. Tuanku Tambusai Ujung, Pekanbaru",
            operationalHours = "24 Jam",
            status = "Aktif",
            description = "Terminal penumpang tipe A yang melayani angkutan antar kota dan antar provinsi di Kota Pekanbaru."
        ),
        FacilityModel(
            id = 8,
            name = "Lapangan Padel Pekanbaru",
            category = "Olahraga",
            location = "Jl. Riau, Pekanbaru",
            operationalHours = "06.00 - 22.00 WIB",
            status = "Aktif",
            description = "Fasilitas olahraga modern untuk masyarakat umum dan komunitas olahraga di Kota Pekanbaru."
        ),
        FacilityModel(
            id = 9,
            name = "Masjid Raya An-Nur",
            category = "Tempat Ibadah",
            location = "Jl. Hangtuah, Pekanbaru",
            operationalHours = "24 Jam",
            status = "Aktif",
            description = "Masjid agung kebanggaan Provinsi Riau dengan halaman luas, area parkir tertata, dan kegiatan keagamaan."
        ),
        FacilityModel(
            id = 10,
            name = "Mal Pelayanan Publik (MPP) Pekanbaru",
            category = "Fasilitas Umum",
            location = "Jl. Jend. Sudirman No. 464, Pekanbaru",
            operationalHours = "08.00 - 16.00 WIB",
            status = "Aktif",
            description = "Pusat layanan publik terpadu untuk pengurusan administrasi kependudukan, perizinan, dan layanan masyarakat."
        )
    )

    fun getByCategory(category: String): List<FacilityModel> {
        if (category.equals("Semua", ignoreCase = true)) return defaultFacilities
        return defaultFacilities.filter { it.category.equals(category, ignoreCase = true) }
    }

    fun firstByCategory(category: String): FacilityModel? {
        return defaultFacilities.firstOrNull { it.category.equals(category, ignoreCase = true) }
    }

    fun toModel(entity: FacilityEntity): FacilityModel {
        return FacilityModel(
            id = 1000 + entity.id,
            name = entity.name,
            category = entity.category,
            location = entity.location,
            operationalHours = entity.operationalHours,
            status = entity.status,
            description = entity.description,
            imageRes = R.drawable.logo_smart_facility,
            imageUri = entity.imageUri
        )
    }
}
