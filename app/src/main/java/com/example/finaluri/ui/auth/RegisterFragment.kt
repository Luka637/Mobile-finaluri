package com.example.finaluri.ui.auth

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.example.finaluri.R
import com.example.finaluri.databinding.FragmentRegisterBinding

// რეგისტრაციის გვერდის ფრაგმენტი
class RegisterFragment : Fragment() {

    // ViewBinding ობიექტი
    private var _binding: FragmentRegisterBinding? = null
    private val binding get() = _binding!!

    // რეგისტრაციის ViewModel
    private val viewModel: RegisterViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        // ViewBinding-ის ინიციალიზაცია
        _binding = FragmentRegisterBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, run: Bundle?) {
        super.onViewCreated(view, run)

        // ანგარიშის შექმნის ღილაკზე დაჭერის დამუშავება
        binding.btnCreateAccount.setOnClickListener {
            val username = binding.etRegUsername.text.toString()
            val password = binding.etRegPassword.text.toString()
            viewModel.registerUser(username, password)
        }

        // შესვლის გვერდზე გადასვლის ღილაკი
        binding.btnGotoLogin.setOnClickListener {
            findNavController().navigate(R.id.action_register_to_login)
        }

        // უკან დაბრუნების ღილაკი
        binding.btnBack.setOnClickListener {
            findNavController().popBackStack()
        }

        // რეგისტრაციის სტატუსზე დაკვირვება
        viewModel.authState.observe(viewLifecycleOwner) { status ->
            if (status == "Status: Account created.") {
                Toast.makeText(context, status, Toast.LENGTH_LONG).show()
                // ველების გასუფთავება წარმატებული რეგისტრაციის შემდეგ
                binding.etRegUsername.text?.clear()
                binding.etRegPassword.text?.clear()

                // ავტორიზაციის გვერდზე დაბრუნება
                findNavController().popBackStack()
            } else if (status != "Processing registration...") {
                // შეცდომის შეტყობინების ჩვენება
                Toast.makeText(context, status, Toast.LENGTH_LONG).show()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        // ViewBinding-ის გასუფთავება
        _binding = null
    }
}