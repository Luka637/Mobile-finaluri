package com.example.finaluri.ui.auth

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.firebase.database.FirebaseDatabase
import com.example.finaluri.data.model.User

// რეგისტრაციის გვერდის მონაცემების მართვის ViewModel
class RegisterViewModel : ViewModel() {

    // ავტორიზაციის სტატუსის LiveData
    private val _authState = MutableLiveData<String>()
    val authState: LiveData<String> = _authState

    // Firebase მომხმარებლების ბაზის ლინკი
    private val databaseRef =
        FirebaseDatabase.getInstance("https://mobile-finaluri-default-rtdb.europe-west1.firebasedatabase.app")
            .getReference("users")

    // ახალი მომხმარებლის რეგისტრაციის ფუნქცია
    fun registerUser(username: String, passwordRaw: String) {
        val cleanUsername = username.trim()

        // ვალიდაცია: პაროლის სიგრძე უნდა იყოს მინიმუმ 5 სიმბოლო
        if (cleanUsername.isEmpty() || passwordRaw.length < 5) {
            _authState.value = "Error: Password must be 5 characters at least!!!"
            return
        }

        _authState.value = "Processing registration..."

        // შემოწმება: არსებობს თუ არა მომხმარებელი ამ სახელით
        databaseRef.child(cleanUsername).get().addOnSuccessListener { snapshot ->
            if (snapshot.exists()) {
                _authState.value = "Error: Username is already taken!"
            } else {
                // ახალი მომხმარებლის ობიექტის შექმნა
                val newUser = User(username = cleanUsername, passwordHash = passwordRaw)

                // მონაცემების შენახვა Firebase-ში
                databaseRef.child(cleanUsername).setValue(newUser)
                    .addOnSuccessListener {
                        _authState.value = "Status: Account created."
                    }
                    .addOnFailureListener {
                        _authState.value = "Error: Database connection issue."
                    }
            }
        }.addOnFailureListener {
            _authState.value = "Error: Failed to reach network storage."
        }
    }
}