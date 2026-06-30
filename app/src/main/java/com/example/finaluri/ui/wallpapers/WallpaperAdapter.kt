package com.example.finaluri.ui.wallpapers

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.finaluri.databinding.ItemWallpaperBinding
import com.example.finaluri.data.model.Wallpaper

// ფონური სურათების სიის (Grid) ადაპტერი
class WallpaperAdapter(
    private val wallpapers: List<Wallpaper>, // სურათების სია
    private val onDownloadClick: (Wallpaper) -> Unit // გადმოწერის ღილაკზე დაჭერის ფუნქცია
) : RecyclerView.Adapter<WallpaperAdapter.WallpaperViewHolder>() {

    // ViewHolder ViewBinding-ის გამოსაყენებლად
    class WallpaperViewHolder(val binding: ItemWallpaperBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): WallpaperViewHolder {
        // ელემენტის დიზაინის შექმნა
        val binding = ItemWallpaperBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return WallpaperViewHolder(binding)
    }

    override fun onBindViewHolder(holder: WallpaperViewHolder, position: Int) {
        val wallpaper = wallpapers[position]
        with(holder.binding) {
            // გადმოწერის ღილაკზე დაჭერის დამუშავება
            btnDownload.setOnClickListener { onDownloadClick(wallpaper) }

            // სურათის ჩატვირთვა Glide-ის მეშვეობით URL-დან
            Glide.with(ivWallpaper.context)
                .load(wallpaper.imageUrl)
                .placeholder(com.example.finaluri.R.color.input_field_bg) // დროებითი ფონი
                .error(com.example.finaluri.R.color.input_field_bg) // შეცდომის ფონი
                .into(ivWallpaper)
        }
    }

    // ელემენტების საერთო რაოდენობა
    override fun getItemCount(): Int = wallpapers.size
}