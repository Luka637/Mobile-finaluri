package com.example.finaluri.ui.auth

import android.content.Context
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.firebase.database.FirebaseDatabase
import com.example.finaluri.data.model.User

// შესვლის გვერდის მონაცემების მართვის ViewModel
class LoginViewModel : ViewModel() {

    // შესვლის სტატუსის LiveData
    private val _loginState = MutableLiveData<String>()
    val loginState: LiveData<String> = _loginState

    // Firebase მომხმარებლების ბაზის ლინკი
    private val databaseRef =
        FirebaseDatabase.getInstance("https://mobile-finaluri-default-rtdb.europe-west1.firebasedatabase.app")
            .getReference("users")

    // მომხმარებლის სისტემაში შესვლის ფუნქცია
    fun loginUser(rawUsername: String, passwordRaw: String) {
        // username-ის გასუფთავება სიმბოლოებისგან
        val filteredUsername = rawUsername.trim().replace(Regex("[^a-zA-Z0-9_-]"), "")

        // ვალიდაცია: ცარიელი ველების შემოწმება
        if (filteredUsername.isEmpty() || passwordRaw.isEmpty()) {
            _loginState.value = "Invalid username or password."
            return
        }

        _loginState.value = "Authenticating user..."

        // მომხმარებლის მონაცემების წამოღება Firebase-დან
        databaseRef.child(filteredUsername).get().addOnSuccessListener { snapshot ->
            if (snapshot.exists()) {
                val user = snapshot.getValue(User::class.java)

                // პაროლის შემოწმება
                if (user != null && user.passwordHash == passwordRaw) {
                    _loginState.value = "Success:$filteredUsername"
                } else {
                    _loginState.value = "Invalid username or password."
                }
            } else {
                _loginState.value = "Invalid username or password."
            }
        }.addOnFailureListener {
            _loginState.value = "Database authentication connection failure."
        }
    }

    // სისტემიდან გამოსვლის ფუნქცია
    fun logoutUser(context: Context) {
        val sharedPref = context.getSharedPreferences("GameCenterPrefs", Context.MODE_PRIVATE)

        // ლოკალური მეხსიერებიდან მომხმარებლის წაშლა ანუ სესიის დასრულება
        sharedPref.edit().remove("remember_user").apply()

        _loginState.value = "Status: Logged Out"
    }
}