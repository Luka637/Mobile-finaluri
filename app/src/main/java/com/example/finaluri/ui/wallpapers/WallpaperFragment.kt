package com.example.finaluri.ui.wallpapers

import android.app.DownloadManager
import android.content.Context
import android.net.Uri
import android.os.Bundle
import android.os.Environment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.example.finaluri.databinding.FragmentWallpapersBinding

// ფონური სურათების გვერდის ფრაგმენტი
class WallpaperFragment : Fragment() {

    // ViewBinding ობიექტი ელემენტებზე წვდომისთვის
    private var _binding: FragmentWallpapersBinding? = null
    private val binding get() = _binding!!

    // ფონური სურათების ViewModel
    private val viewModel: WallpaperViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        // ViewBinding-ის ინიციალიზაცია
        _binding = FragmentWallpapersBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, run: Bundle?) {
        super.onViewCreated(view, run)

        // მონაცემებზე დაკვირვება და ადაპტერის შექმნა
        viewModel.wallpapersList.observe(viewLifecycleOwner) { wallpapers ->
            val adapter = WallpaperAdapter(wallpapers) { wallpaper ->
                // გადმოწერის ფუნქციის გამოძახება
                downloadWallpaper(wallpaper.imageUrl, wallpaper.title)
            }
            // RecyclerView-სთვის ადაპტერის მინიჭება
            binding.rvWallpapersGrid.adapter = adapter
        }
    }

    // სურათის გადმოწერის ლოგიკა DownloadManager-ის გამოყენებით, ტელეში შესანახად Download ფოლდერში
    private fun downloadWallpaper(url: String, title: String) {
        if (url.isEmpty()) {
            Toast.makeText(context, "Invalid image URL", Toast.LENGTH_SHORT).show()
            return
        }

        try {
            // გადმოწერის მოთხოვნის მომზადება
            val request = DownloadManager.Request(Uri.parse(url))
                .setTitle(title) // შეტყობინების სათაური
                .setDescription("Downloading wallpaper...") // აღწერა
                .setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED) // სტატუსის ჩვენება
                .setDestinationInExternalPublicDir(
                    Environment.DIRECTORY_DOWNLOADS,
                    "$title.jpg"
                ) // შენახვის ადგილი
                .setAllowedOverMetered(true)
                .setAllowedOverRoaming(true)

            // გადმოწერის სერვისის დაწყება
            val downloadManager =
                requireContext().getSystemService(Context.DOWNLOAD_SERVICE) as DownloadManager
            downloadManager.enqueue(request)

            Toast.makeText(context, "Download started: $title", Toast.LENGTH_SHORT).show()
        } catch (e: Exception) {
            // შეცდომის ჩვენება წარუმატებლობის შემთხვევაში
            Toast.makeText(context, "Download failed: ${e.message}", Toast.LENGTH_LONG).show()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        // ViewBinding-ის გასუფთავება
        _binding = null
    }
}