package com.HayriyeNisaOzkan.kitapligim

import android.content.Intent
import android.os.Bundle
import android.widget.RadioButton
import androidx.appcompat.app.AppCompatActivity
import com.HayriyeNisaOzkan.kitapligim.databinding.ActivityKitapEkleBinding

class KitapEkleActivity : AppCompatActivity() {

    private lateinit var binding: ActivityKitapEkleBinding

    companion object {
        const val EXTRA_EKLENEN_ID = "extra_eklenen_id"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityKitapEkleBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnKaydet.setOnClickListener {
            val ad = binding.etKitapAd.text.toString().trim()
            val yazar = binding.etYazar.text.toString().trim()
            val sayfaStr = binding.etSayfaSayisi.text.toString().trim()

            var hatali = false

            if (ad.isEmpty()) {
                binding.etKitapAd.error = getString(R.string.hata_bos)
                hatali = true
            }

            if (yazar.isEmpty()) {
                binding.etYazar.error = getString(R.string.hata_bos)
                hatali = true
            }

            val sayfa = sayfaStr.toIntOrNull()
            if (sayfa == null || sayfa !in 1..5000) {
                binding.etSayfaSayisi.error = getString(R.string.hata_sayfa)
                hatali = true
            }

            if (hatali || sayfa == null) return@setOnClickListener

            val seciliId = binding.rgTur.checkedRadioButtonId
            val seciliRadio = findViewById<RadioButton>(seciliId)
            val tur = seciliRadio?.text?.toString() ?: "Roman"

            val yeniKitap = KitapDeposu.kitapEkle(ad = ad, yazar = yazar, tur = tur, sayfaSayisi = sayfa)
            val cevap = Intent().apply {
                putExtra(EXTRA_EKLENEN_ID, yeniKitap.id)
            }
            setResult(RESULT_OK, cevap)
            finish()
        }
    }
}
