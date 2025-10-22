package com.nane.postest3

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.postpmob3.databinding.ActivityMainBinding
import com.nane.postest3.ResultActivity

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnSimpan.setOnClickListener {
            val namaLengkap = binding.etNama.text.toString()
            val namaPengguna = binding.etUsername.text.toString()
            val alamatEmail = binding.etEmail.text.toString()
            val umurPengguna = binding.etUmur.text.toString()
            val kataSandi = binding.etPassword.text.toString()
            val konfirmasiSandi = binding.etKonfirmasi.text.toString()

            val jenisKelamin = when (binding.rgGender.checkedRadioButtonId) {
                binding.rbLaki.id -> "Laki-laki"
                binding.rbPerempuan.id -> "Perempuan"
                else -> "Belum dipilih"
            }

// set warna background sesuai pilihan
            when (jenisKelamin) {
                "Laki-laki" -> binding.rgGender.setBackgroundColor(Color.GRAY)
                "Perempuan" -> binding.rgGender.setBackgroundColor(Color.MAGENTA)
                else -> binding.rgGender.setBackgroundColor(Color.TRANSPARENT)
            }


            if (kataSandi == konfirmasiSandi) {
                val intent = Intent(this, ResultActivity::class.java).apply {
                    putExtra("namaLengkap", namaLengkap)
                    putExtra("namaPengguna", namaPengguna)
                    putExtra("alamatEmail", alamatEmail)
                    putExtra("umurPengguna", umurPengguna)
                    putExtra("jenisKelamin", jenisKelamin)
                }
                startActivity(intent)
            } else {
                Toast.makeText(
                    this,
                    "Kata sandi dan konfirmasi tidak sama!",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }
}