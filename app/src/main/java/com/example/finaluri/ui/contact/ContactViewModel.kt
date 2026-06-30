package com.example.finaluri.ui.contact

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.finaluri.data.model.SubmissionSummary
import com.google.firebase.database.FirebaseDatabase

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone

// კონტაქტის გვერდის მონაცემების მართვის ViewModel
class ContactViewModel : ViewModel() {

    // ავტორიზაციის სტატუსის შესანახი LiveData
    private val _isUserLoggedIn = MutableLiveData<Boolean>(false)
    val isUserLoggedIn: LiveData<Boolean> = _isUserLoggedIn

    // შეცდომის შეტყობინების შესანახი LiveData
    private val _errorMessage = MutableLiveData<String?>()
    val errorMessage: LiveData<String?> = _errorMessage

    // წარმატებული გაგზავნის ინფორმაციის შესანახი LiveData
    private val _submissionSummary = MutableLiveData<SubmissionSummary?>()
    val submissionSummary: LiveData<SubmissionSummary?> = _submissionSummary

    // ავტორიზაციის სტატუსის მინიჭების ფუნქცია
    fun setLoggedIn(loggedIn: Boolean) {
        _isUserLoggedIn.value = loggedIn
    }

    // კონტაქტის ფორმის გაგზავნის ფუნქცია ვალიდაციით
    fun submitContactForm(
        name: String,
        surname: String,
        email: String,
        phone: String,
        message: String
    ) {
        // 1: ავტორიზაციის შემოწმება
        if (_isUserLoggedIn.value != true) {
            _errorMessage.value = "Access Denied: Please log in first."
            return
        }

        // 2: სავალდებულო ველების შემოწმება
        if (name.isBlank() || surname.isBlank() || email.isBlank() || message.isBlank()) {
            _errorMessage.value = "Please fill out all required fields."
            return
        }

        // 3: Gmail მისამართის შემოწმება რომ იყოს @gmail.com დაბოლოებით
        if (!email.lowercase().endsWith("@gmail.com")) {
            _errorMessage.value = "Please use a Gmail address!(gmail.com)"
            return
        }

        // 4: ტელეფონის ნომრის სიგრძის შემოწმება, მაგრამ არასავალდებულო
        if (phone.isNotBlank() && phone.length < 9) {
            _errorMessage.value = "Phone number must be at least 9 characters long."
            return
        }

        // ტექსტების გასუფთავება ზედმეტი ჰარებისგან (space-ები)
        val cleanName = name.trim()
        val cleanSurname = surname.trim()

        // Firebase-თან დაკავშირება
        val database =
            FirebaseDatabase.getInstance("https://mobile-finaluri-default-rtdb.europe-west1.firebasedatabase.app")

        // თარიღის ფორმატირება საქართველოს დროით (GMT+4)
        val sdf = SimpleDateFormat("dd/MM/yyyy HH:mm:ss", Locale.getDefault())
        sdf.timeZone = TimeZone.getTimeZone("GMT+4")
        val currentTimeInGeorgia = sdf.format(Date())

        // უნიკალური ID-ს შექმნა შეტყობინებისთვის, ანუ სათაურში რო იყოს ასე firebase კონსოლში
        val idFormat = SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault())
        idFormat.timeZone = TimeZone.getTimeZone("GMT+4")
        val messageId = "msg_${cleanName.replace(" ", "_")}_${idFormat.format(Date())}"

        // შეტყობინების შენახვის ადგილი ბაზაში
        val contactRef = database.getReference("contact_messages").child(messageId)

        // მონაცემების ობიექტის შექმნა
        val submission = SubmissionSummary(
            name = cleanName,
            surname = cleanSurname,
            email = email.trim(),
            phone = phone.trim(),
            message = message.trim(),
            timestamp = currentTimeInGeorgia
        )

        // მონაცემების გაგზავნა ბაზაში
        contactRef.setValue(submission)
            .addOnSuccessListener {
                _errorMessage.value = null
                _submissionSummary.value = submission
            }
            .addOnFailureListener {
                _errorMessage.value = "Failed to send message. Please try again."
            }
    }

    // ფორმის სტატუსის გასუფთავება
    fun resetFormState() {
        _submissionSummary.value = null
        _errorMessage.value = null
    }

    // შეცდომის შეტყობინების გასუფთავება
    fun clearError() {
        _errorMessage.value = null
    }
}