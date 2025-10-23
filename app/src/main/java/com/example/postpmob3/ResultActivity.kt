package com.example.postpmob3

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.postpmob3.databinding.ActivityResultBinding

class ResultActivity : AppCompatActivity() {

    private lateinit var binding: ActivityResultBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityResultBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val namaLengkap = intent.getStringExtra("namaLengkap") ?: "-"
        val namaPengguna = intent.getStringExtra("namaPengguna") ?: "-"
        val alamatEmail = intent.getStringExtra("alamatEmail") ?: "-"
        val umurPengguna = intent.getStringExtra("umurPengguna") ?: "-"
        val jenisKelamin = intent.getStringExtra("jenisKelamin") ?: "-"

        val hasilText = """
            Nama Lengkap: $namaLengkap
            Username: $namaPengguna
            Email: $alamatEmail
            Umur: $umurPengguna
            Jenis Kelamin: $jenisKelamin
        """.trimIndent()

        binding.tvData.text = hasilText
    }
}
