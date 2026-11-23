package com.milan.smartcafe

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ListView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class OrderHistoryActivity : AppCompatActivity() {
    private lateinit var databaseHelper: DatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_order_history)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        databaseHelper = DatabaseHelper(this)

        val orderListView = findViewById<ListView>(R.id.orderListView)
        val orderBackToMenuButton = findViewById<Button>(R.id.orderBackToMenuButton)
        val orderBackToCartButton = findViewById<Button>(R.id.orderBackToCartButton)

        val orders = databaseHelper.getOrderHistory(1)

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_list_item_1,
            orders
        )

        orderListView.adapter = adapter

        orderBackToMenuButton.setOnClickListener {
            val intent = Intent(this, MenuViewActivity::class.java)
            startActivity(intent)
        }

        orderBackToCartButton.setOnClickListener {
            val intent = Intent(this, CartViewActivity::class.java)
            startActivity(intent)
        }
    }
}