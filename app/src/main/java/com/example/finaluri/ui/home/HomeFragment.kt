package com.example.finaluri.ui.home

import android.app.Dialog
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.Window
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.bumptech.glide.Glide
import com.example.finaluri.databinding.FragmentHomeBinding
import com.example.finaluri.databinding.DialogAboutBinding

// მთავარი გვერდის ფრაგმენტი
class HomeFragment : Fragment() {

    // ViewBinding-ის დროებითი ობიექტი მეხსიერების გაჟონვის თავიდან ასაცილებლად
    private var _binding: FragmentHomeBinding? = null

    // ViewBinding-ის ობიექტი ელემენტებზე წვდომისთვის
    private val binding get() = _binding!!

    // მთავარი გვერდის ViewModel მონაცემების მართვისთვის
    private val viewModel: HomeViewModel by viewModels()

    // "შესახებ" სექციის ViewModel მონაცემებისთვის
    private val aboutViewModel: AboutViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        // ViewBinding-ის ინიციალიზაცია
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Firebase-დან სურათების ლინკების წამოღება
        viewModel.fetchCloudLinks()

        // სურათების მონაცემებზე დაკვირვება და Glide-ით ჩატვირთვა. ეს სურათებისთვის საჭიროა
        viewModel.imagesData.observe(viewLifecycleOwner) { images ->
            if (images.homeBanner.isNotEmpty()) {
                Glide.with(this)
                    .load(images.homeBanner)
                    .into(binding.ivMainBanner)
            }
        }

        // სახალისო რჩევის ღილაკი
        binding.btnSurprise.setOnClickListener {
            viewModel.getRandomSurpriseTip()
        }

        // რჩევის ტექსტის განახლება ეკრანზე
        viewModel.surpriseTip.observe(viewLifecycleOwner) { tip ->
            binding.tvTip.text = tip
        }

        // "შესახებ" ფანჯრის გახსნა
        binding.cvAboutTrigger.setOnClickListener {
            showAboutDialog()
        }
    }

    // "შესახებ" მცურავი ფანჯრის ჩვენება
    private fun showAboutDialog() {
        val dialog = Dialog(requireContext())
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)

        // დიალოგური ფანჯრის ViewBinding-ის მომზადება
        val dialogBinding = DialogAboutBinding.inflate(layoutInflater)
        dialog.setContentView(dialogBinding.root)

        // ფონის გამჭვირვალობა მომრგვალებული კუთხეებისთვის
        dialog.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        // მონაცემების წამოღება AboutViewModel-დან და ეკრანზე ჩვენება
        aboutViewModel.introText.observe(viewLifecycleOwner) { text ->
            dialogBinding.tvDialogIntro.text = text
        }
        aboutViewModel.featuresText.observe(viewLifecycleOwner) { text ->
            dialogBinding.tvDialogFeatures.text = text
        }
        aboutViewModel.historyText.observe(viewLifecycleOwner) { text ->
            dialogBinding.tvDialogHistory.text = text
        }

        // დიალოგური ფანჯრის დახურვა
        dialogBinding.btnCloseDialog.setOnClickListener {
            dialog.dismiss()
        }

        dialog.show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        // ViewBinding-ის გასუფთავება
        _binding = null
    }
}