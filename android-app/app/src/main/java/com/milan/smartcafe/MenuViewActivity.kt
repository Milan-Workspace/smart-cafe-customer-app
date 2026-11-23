package com.milan.smartcafe

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.milan.smartcafe.databinding.ActivityMenuViewBinding

class MenuViewActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMenuViewBinding
    private lateinit var databaseHelper: DatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMenuViewBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        databaseHelper = DatabaseHelper(this)

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_list_item_1,
            databaseHelper.getMenuItemList()
        )

        binding.menuListView.adapter = adapter

        binding.menuCoffeeButton.setOnClickListener {
            databaseHelper.seedDatabase()

            Toast.makeText(
                this,
                "Coffee menu selected",
                Toast.LENGTH_SHORT
            ).show()
        }

        binding.menuBackToSignInButton.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }

        binding.menuBackToRegisterButton.setOnClickListener {
            val intent = Intent(this, RegisterActivity::class.java)
            startActivity(intent)
        }

        binding.goToCartButton.setOnClickListener {
            val intent = Intent(this, CartViewActivity::class.java)
            startActivity(intent)
        }

        var selectedPosition = -1

        binding.menuListView.setOnItemClickListener {_, _, position, _ ->
            selectedPosition = position
        }

        binding.addToCartButton.setOnClickListener {
            if (selectedPosition == -1) {
                Toast.makeText(
                    this,
                    "Select a menu item first",
                    Toast.LENGTH_SHORT
                ).show()

                return@setOnClickListener
            }

            val menuItemId = selectedPosition + 1
            val result = databaseHelper.insertCartItem(1, menuItemId, 1)

            if (result != -1L) {
                Toast.makeText(
                    this,
                    "Item added to cart",
                    Toast.LENGTH_SHORT
                ).show()
            } else {
                Toast.makeText(
                    this,
                    "Could not add item to cart",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }
}