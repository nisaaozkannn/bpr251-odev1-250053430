package com.HayriyeNisaOzkan.kitapligim

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.HayriyeNisaOzkan.kitapligim.databinding.ItemKitapBinding

class KitapAdapter(
    private var kitaplar: MutableList<Kitap>,
    private val tiklamaOlayi: (Kitap) -> Unit
) : RecyclerView.Adapter<KitapAdapter.KitapViewHolder>() {

    inner class KitapViewHolder(val binding: ItemKitapBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): KitapViewHolder {
        val binding = ItemKitapBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return KitapViewHolder(binding)
    }

    override fun onBindViewHolder(holder: KitapViewHolder, position: Int) {
        val kitap = kitaplar[position]
        val context = holder.itemView.context

        holder.binding.tvKitapAdi.text = kitap.ad
        holder.binding.tvYazar.text = kitap.yazar
        holder.binding.tvTur.text = kitap.tur

        if (kitap.okunduMu()) {
            val yildizlar = kitap.puan?.let {
                context.getString(R.string.yildiz).repeat(it)
            } ?: ""
            holder.binding.tvDurum.text = "${context.getString(R.string.okundu)} $yildizlar".trim()
            holder.binding.layoutSatir.setBackgroundColor(
                ContextCompat.getColor(context, R.color.durum_bitti)
            )
        } else {
            if (kitap.okunanSayfa == 0) {
                holder.binding.tvDurum.text = context.getString(R.string.henuz_baslanmadi)
            } else {
                val yuzde = (kitap.okunanSayfa * 100) / kitap.sayfaSayisi
                holder.binding.tvDurum.text = context.getString(
                    R.string.sayfa_durumu,
                    kitap.okunanSayfa,
                    kitap.sayfaSayisi,
                    yuzde
                )
            }
            holder.binding.layoutSatir.setBackgroundColor(
                ContextCompat.getColor(context, R.color.white)
            )
        }

        holder.itemView.setOnClickListener {
            tiklamaOlayi(kitap)
        }
    }

    override fun getItemCount(): Int = kitaplar.size

    fun listeyiGuncelle(yeniListe: List<Kitap>) {
        kitaplar.clear()
        kitaplar.addAll(yeniListe)
        notifyDataSetChanged()
    }
}
