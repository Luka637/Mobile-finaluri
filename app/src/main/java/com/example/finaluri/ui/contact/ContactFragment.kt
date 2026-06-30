package com.example.finaluri.ui.contact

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
import com.example.finaluri.databinding.FragmentContactBinding
import com.example.finaluri.ui.auth.LoginViewModel

// კონტაქტის გვერდის ფრაგმენტი
class ContactFragment : Fragment() {

    // ViewBinding ობიექტი
    private var _binding: FragmentContactBinding? = null
    private val binding get() = _binding!!

    // კონტაქტის გვერდის ViewModel
    private val contactViewModel: ContactViewModel by viewModels()

    // ავტორიზაციის ViewModel სესიის სამართავად
    private val loginViewModel: LoginViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        // ViewBinding-ის ინიციალიზაცია
        _binding = FragmentContactBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, run: Bundle?) {
        super.onViewCreated(view, run)

        // მომხმარებლის სესიის შემოწმება ლოკალურ მეხსიერებაში
        val sharedPref = activity?.getSharedPreferences("GameCenterPrefs", Context.MODE_PRIVATE)
        val savedUser = sharedPref?.getString("remember_user", null)

        // ავტორიზაციის სტატუსის განახლება ViewModel-ში
        if (savedUser != null) {
            contactViewModel.setLoggedIn(true)
        } else {
            contactViewModel.setLoggedIn(false)
        }

        // სესიის ცვლილებაზე დაკვირვება და ღილაკის ტექსტის განახლება
        contactViewModel.isUserLoggedIn.observe(viewLifecycleOwner) { loggedIn ->
            binding.btnAuthAction.text = if (loggedIn) "Logout" else "Log In"
        }

        // ავტორიზაციის/გასვლის ღილაკზე დაჭერის მუშაობა
        binding.btnAuthAction.setOnClickListener {
            if (contactViewModel.isUserLoggedIn.value == true) {
                // მომხმარებლის სისტემიდან გამოსვლა
                loginViewModel.logoutUser(requireContext())
                contactViewModel.setLoggedIn(false)
                Toast.makeText(context, "Session destroyed successfully.", Toast.LENGTH_SHORT)
                    .show()
            } else {
                // ავტორიზაციის გვერდზე გადასვლა
                findNavController().navigate(R.id.action_contact_to_login)
            }
        }

        // ფორმის გაგზავნის ღილაკზე დაჭერის შემდეგ
        binding.btnSubmit.setOnClickListener {
            contactViewModel.submitContactForm(
                name = binding.etName.text.toString(),
                surname = binding.etSurname.text.toString(),
                email = binding.etEmail.text.toString(),
                phone = binding.etPhone.text.toString(),
                message = binding.etMessage.text.toString()
            )
        }

        // შეცდომის შეტყობინებებზე დაკვირვება
        contactViewModel.errorMessage.observe(viewLifecycleOwner) { error ->
            if (error != null) {
                Toast.makeText(context, error, Toast.LENGTH_LONG).show()
                // შეცდომის გასუფთავება ჩვენების შემდეგ
                contactViewModel.clearError()
            }
        }

        // წარმატებულ გაგზავნაზე ტოასტი
        contactViewModel.submissionSummary.observe(viewLifecycleOwner) { summary ->
            if (summary != null) {
                Toast.makeText(
                    context,
                    "Message sent successfully to Game Center!",
                    Toast.LENGTH_LONG
                ).show()

                // ფორმის ველების გასუფთავება
                binding.etName.text?.clear()
                binding.etSurname.text?.clear()
                binding.etEmail.text?.clear()
                binding.etPhone.text?.clear()
                binding.etMessage.text?.clear()

                // ViewModel-ის სტატუსის განახლება
                contactViewModel.resetFormState()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        // ViewBinding-ის გასუფთავება
        _binding = null
    }
}