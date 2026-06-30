package com.example.finaluri.ui.trending

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.finaluri.databinding.ItemGameCardBinding
import com.example.finaluri.data.model.Game

// თამაშების სიის ადაპტერი
class GameAdapter(
    private val games: List<Game>, // თამაშების სია
    private val onActionClick: (String) -> Unit // ღილაკზე დაჭერის ფუნქცია
) : RecyclerView.Adapter<GameAdapter.GameViewHolder>() {

    // ViewHolder კლასი ViewBinding-ის გამოყენებით ელემენტების სამართავად
    class GameViewHolder(val binding: ItemGameCardBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): GameViewHolder {
        // სიის თითოეული ელემენტის დიზაინის შექმნა
        val binding = ItemGameCardBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return GameViewHolder(binding)
    }

    override fun onBindViewHolder(holder: GameViewHolder, position: Int) {
        val game = games[position]
        // მონაცემების დაკავშირება ეკრანის ელემენტებთან
        with(holder.binding) {
            // სათაურის მინიჭება
            tvGameTitle.text = game.title

            // აღწერის მინიჭება
            tvGameDescription.text = game.description

            // ღილაკის ტექსტის მინიჭება
            btnAction.text = "Download / Buy"

            // ღილაკზე დაჭერის დამუშავება
            btnAction.setOnClickListener { onActionClick(game.actionUrl) }

            // სურათის ჩატვირთვა Glide-ის გამოყენებით URL ლინკებიდან
            Glide.with(ivGameThumbnail.context)
                .load(game.imageUrl)
                .placeholder(com.example.finaluri.R.color.input_field_bg) // დროებითი ფონი
                .error(com.example.finaluri.R.color.input_field_bg) // შეცდომის ფონი
                .into(ivGameThumbnail)
        }
    }

    // ელემენტების საერთო რაოდენობა
    override fun getItemCount(): Int = games.size
}