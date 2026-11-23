package com.milan.smartcafe

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ListView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class CartViewActivity : AppCompatActivity() {
    private lateinit var databaseHelper: DatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_cart_view)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val cartListView = findViewById<ListView>(R.id.cartListView)
        val placeOrderButton = findViewById<Button>(R.id.placeOrderButton)
        val backToMenuButton = findViewById<Button>(R.id.backToMenuButton)
        val viewOrdersButton = findViewById<Button>(R.id.viewOrdersButton)

        databaseHelper = DatabaseHelper(this)

        val userId = 1

        val cartItems = databaseHelper.getCartItems(userId)

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_list_item_1,
            cartItems
        )

        cartListView.adapter = adapter

        placeOrderButton.setOnClickListener {
            Toast.makeText(
                this,
                "Place order clicked",
                Toast.LENGTH_SHORT
            ).show()

            val result = databaseHelper.insertOrder(
                1,                    // temporary userId
                "2026-11-23 12:00:00",
                "Pending",
                10.00                 // temporary total
            )

            if (result != -1L) {
                Toast.makeText(
                    this,
                    "Order placed successfully",
                    Toast.LENGTH_SHORT
                ).show()
            } else {
                Toast.makeText(
                    this,
                    "Order could not be placed",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        backToMenuButton.setOnClickListener {
            val intent = Intent(this, MenuViewActivity::class.java)
            startActivity(intent)
        }

        viewOrdersButton.setOnClickListener {
            val intent = Intent(this, OrderHistoryActivity::class.java)
            startActivity(intent)
        }
    }
}