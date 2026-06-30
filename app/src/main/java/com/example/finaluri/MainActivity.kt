package com.example.finaluri

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupWithNavController
import com.example.finaluri.databinding.ActivityMainBinding

// მთავარი აქტივობა, რომელიც მართავს აპლიკაციის ძირითად ჩარჩოს
class MainActivity : AppCompatActivity() {

    // ViewBinding ობიექტი ეკრანის ელემენტებზე წვდომისთვის
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // რთავს თანამედროვე edge-to-edge რეჟიმს ეკრანის სრულად გამოსაყენებლად
        enableEdgeToEdge()

        // ViewBinding-ის ინიციალიზაცია და ეკრანის დაკავშირება
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // ლოადინგის თავიდან ეკრანის ხილვადობის ჩართვა
        binding.loadingScreen.loadingScreenRoot.visibility = View.VISIBLE
        // ლოადინგის ანიმაციის გაქრობის ანიმაცია 3 წამის შემდეგ
        binding.loadingScreen.loadingScreenRoot.animate()
            .alpha(0f)
            .setDuration(500)
            .setStartDelay(2500)
            .withEndAction {
                binding.loadingScreen.loadingScreenRoot.visibility = View.GONE
            }

        // სისტემური პანელების (სტატუს ბარი და ნავიგაცია) ზომების გათვალისწინება
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())

            // ზედა დაშორების დამატება სტატუს ბარისთვის, რო ლამაზად ჩანდეს აპი
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, 0)

            // ქვედა დაშორების დამატება მენიუსთვის
            binding.bottomNavigation.setPadding(0, 0, 0, systemBars.bottom)

            insets
        }

        // ნავიგაციის ჰოსტის პოვნა და კონტროლერის მომზადება
        val navHostFragment = supportFragmentManager
            .findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        val navController = navHostFragment.navController

        // ქვედა მენიუს დაკავშირება ნავიგაციასთან
        binding.bottomNavigation.setupWithNavController(navController)
    }
}