package com.HayriyeNisaOzkan.kitapligim

object KitapDeposu {
    private var sonId = 0
    private val kitapListesi = mutableListOf<Kitap>()

    init {
        // Başlanmamış kitaplar (en az 2)
        kitapEkle("Suç ve Ceza", "Fyodor Dostoyevski", "Roman", 687, 0, null)
        kitapEkle("Vakıf", "Isaac Asimov", "Bilim Kurgu", 296, 0, null)

        // Yarım kalmış kitaplar (en az 2)
        kitapEkle("Kürk Mantolu Madonna", "Sabahattin Ali", "Roman", 160, 85, null)
        kitapEkle("Sapiens", "Yuval Noah Harari", "Tarih", 412, 210, null)
        kitapEkle("Atomik Alışkanlıklar", "James Clear", "Kişisel Gelişim", 320, 140, null)

        // Bitmiş ve puanlı kitaplar (en az 2)
        kitapEkle("Dune", "Frank Herbert", "Bilim Kurgu", 712, 712, 5)
        kitapEkle("Simyacı", "Paulo Coelho", "Roman", 184, 184, 4)
        kitapEkle("Nutuk", "Mustafa Kemal Atatürk", "Tarih", 543, 543, 5)
    }

    fun tumKitaplar(): List<Kitap> {
        return kitapListesi.toList()
    }

    fun idIleBul(id: Int): Kitap? {
        return kitapListesi.find { it.id == id }
    }

    fun kitapEkle(
        ad: String,
        yazar: String,
        tur: String,
        sayfaSayisi: Int,
        okunanSayfa: Int = 0,
        puan: Int? = null
    ): Kitap {
        sonId++
        val yeniKitap = Kitap(sonId, ad, yazar, tur, sayfaSayisi, okunanSayfa, puan)
        kitapListesi.add(yeniKitap)
        return yeniKitap
    }

    fun sayfaGuncelle(id: Int, yeniOkunanSayfa: Int): Boolean {
        val kitap = idIleBul(id) ?: return false
        if (yeniOkunanSayfa < 0 || yeniOkunanSayfa > kitap.sayfaSayisi) {
            return false
        }
        kitap.okunanSayfa = yeniOkunanSayfa
        if (!kitap.okunduMu()) {
            kitap.puan = null
        }
        return true
    }

    fun puanVer(id: Int, yeniPuan: Int?): Boolean {
        val kitap = idIleBul(id) ?: return false
        if (!kitap.okunduMu()) {
            return false
        }
        kitap.puan = yeniPuan
        return true
    }

    fun kitapSil(id: Int): Boolean {
        val kitap = idIleBul(id) ?: return false
        return kitapListesi.remove(kitap)
    }
}
