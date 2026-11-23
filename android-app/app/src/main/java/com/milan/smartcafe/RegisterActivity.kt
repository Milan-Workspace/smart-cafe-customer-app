package com.milan.smartcafe

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.util.Patterns
import android.widget.Toast
import com.milan.smartcafe.databinding.ActivityRegisterBinding
import com.google.firebase.auth.FirebaseAuth

class RegisterActivity : AppCompatActivity() {
    private lateinit var binding: ActivityRegisterBinding
    private lateinit var databaseHelper: DatabaseHelper
    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)

        databaseHelper = DatabaseHelper(this)
        auth = FirebaseAuth.getInstance()

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.createAccountButton.setOnClickListener {
            val email = binding.emailInput2.text.toString().trim()
            val password = binding.passwordInput2.text.toString()
            val confirmPassword = binding.confirmPasswordInput.text.toString()
            val displayName = binding.displayNameInput.text.toString()

            when {
                email.isBlank() || password.isBlank() || confirmPassword.isBlank() || displayName.isBlank() -> {
                    binding.errorText2.text = "Complete all fields"
                }

                !Patterns.EMAIL_ADDRESS.matcher(email).matches() -> {
                    binding.errorText2.text = "Enter a valid email address"
                }

                password.length < 8 -> {
                    binding.errorText2.text = "Password must contain at least 8 characters"
                }

                password != confirmPassword -> {
                    binding.errorText2.text = "Passwords do not match"
                }

                else -> {
                    binding.errorText2.text = ""

                    auth.createUserWithEmailAndPassword(
                        email,
                        password
                    ).addOnCompleteListener(this) { task ->
                        if (task.isSuccessful) {
                            val firebaseUid = auth.currentUser?.uid ?: ""
                            registerDatabase(
                                firebaseUid,
                                email,
                                displayName
                            )
                        } else {
                            binding.errorText2.text =
                                task.exception?.message
                                    ?: "Account registration failed"
                        }
                    }
                }
            }
        }

        binding.backToSignInButton.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }
    }

    private fun registerDatabase(firebaseUid: String, email: String, displayName: String) {
        val insertedRowId = databaseHelper.insertUser(firebaseUid, email, displayName)
        if (insertedRowId != -1L) {
            Toast.makeText(this, "Account registration successful", Toast.LENGTH_SHORT).show()
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
        } else {
            Toast.makeText(this, "Account registration unsuccessful", Toast.LENGTH_SHORT).show()
        }
    }
}