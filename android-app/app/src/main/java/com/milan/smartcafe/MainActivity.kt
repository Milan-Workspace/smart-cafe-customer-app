package com.milan.smartcafe

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.firebase.auth.FirebaseAuth
import com.milan.smartcafe.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        auth = FirebaseAuth.getInstance()

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        binding.loginButton.setOnClickListener {
            val email = binding.emailInput.text.toString().trim()
            val password = binding.passwordInput.text.toString()

            when {
                email.isBlank() && password.isBlank() -> {
                    binding.errorText.text = "Enter your email and password"
                }

                email.isBlank() -> {
                    binding.errorText.text = "Enter your email"
                }

                password.isBlank() -> {
                    binding.errorText.text = "Enter your password"
                }

                else -> {
                    binding.errorText.text = ""

                    auth.signInWithEmailAndPassword(
                        email,
                        password
                    ).addOnCompleteListener(this) { task -> if (task.isSuccessful) {
                            startActivity(Intent(
                                    this,
                                    MenuViewActivity::class.java
                                )
                            )
                            finish()
                        } else {
                            binding.errorText.text =
                                "Invalid email or password"
                        }
                    }
                }
            }
        }

        binding.goToRegisterButton.setOnClickListener {
            val intent = Intent(this, RegisterActivity::class.java)
            startActivity(intent)
        }

        binding.goToMenuButton.setOnClickListener {
            val intent = Intent(this, MenuViewActivity::class.java)
            startActivity(intent)
        }
    }
}