package com.example.finaluri.ui.auth

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.example.finaluri.R
import com.example.finaluri.databinding.FragmentLoginBinding

// ავტორიზაციის, შესვლის გვერდის ფრაგმენტი
class LoginFragment : Fragment() {

    // ViewBinding-ის ობიექტი
    private var _binding: FragmentLoginBinding? = null
    private val binding get() = _binding!!

    // ავტორიზაციის ViewModel
    private val viewModel: LoginViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        // ViewBinding-ის ინიციალიზაცია
        _binding = FragmentLoginBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, run: Bundle?) {
        super.onViewCreated(view, run)

        // შესვლის ღილაკზე დაჭერის დამუშავება
        binding.btnLogin.setOnClickListener {
            val username = binding.etLoginUsername.text.toString()
            val password = binding.etLoginPassword.text.toString()
            viewModel.loginUser(username, password)
        }

        // რეგისტრაციის გვერდზე გადასვლის ღილაკი
        binding.btnGotoRegister.setOnClickListener {
            findNavController().navigate(R.id.action_login_to_register)
        }

        // უკან დაბრუნების ღილაკი
        binding.btnBack.setOnClickListener {
            findNavController().popBackStack()
        }

        // ავტორიზაციის სტატუსის ცვლილებაზე დაკვირვება
        viewModel.loginState.observe(viewLifecycleOwner) { result ->
            if (result.startsWith("Success:")) {
                val activeUser = result.substringAfter("Success:")

                // მომხმარებლის ინფორმაციის შენახვა ლოკალურ მეხსიერებაში. ანუ სესიისთვის
                val sharedPref =
                    activity?.getSharedPreferences("GameCenterPrefs", Context.MODE_PRIVATE)
                sharedPref?.edit()?.putString("remember_user", activeUser)?.apply()

                Toast.makeText(context, "Welcome back, $activeUser!", Toast.LENGTH_SHORT).show()

                // ტექსტური ველების გასუფთავება
                binding.etLoginUsername.text?.clear()
                binding.etLoginPassword.text?.clear()

                // წინა გვერდზე, კონტაქტზე დაბრუნება
                findNavController().popBackStack()
            } else if (result != "Authenticating user...") {
                // შეცდომის ჩვენება
                Toast.makeText(context, result, Toast.LENGTH_LONG).show()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        // ViewBinding-ის გასუფთავება
        _binding = null
    }
}