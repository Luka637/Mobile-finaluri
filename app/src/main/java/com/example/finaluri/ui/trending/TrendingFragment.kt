package com.example.finaluri.ui.trending

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.example.finaluri.databinding.FragmentTrendingBinding

// ტრენდული თამაშების გვერდის ფრაგმენტი
class TrendingFragment : Fragment() {

    // ViewBinding-ის ობიექტი ელემენტებზე წვდომისთვის
    private var _binding: FragmentTrendingBinding? = null
    private val binding get() = _binding!!

    // ტრენდული თამაშების ViewModel
    private val viewModel: TrendingViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        // ViewBinding-ის ინიციალიზაცია
        _binding = FragmentTrendingBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, run: Bundle?) {
        super.onViewCreated(view, run)

        // თამაშების სიაზე დაკვირვება და ადაპტერის მომზადება
        viewModel.trendingGames.observe(viewLifecycleOwner) { gameList ->
            // ადაპტერის შექმნა და დაჭერისას გადავა ბრაუზერში, ანუ ლინკს ნახავს
            val adapter = GameAdapter(gameList) { targetUrl ->
                // სისტემური intent-ის გამოყენება ბმულის გასახსნელად
                val intent = Intent(Intent.ACTION_VIEW, Uri.parse(targetUrl))
                startActivity(intent)
            }
            // სიის ელემენტის (RecyclerView) დაკავშირება ადაპტერთან
            binding.rvGamesList.adapter = adapter
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        // ViewBinding-ის გასუფთავება მეხსიერების დასაზოგად
        _binding = null
    }
}