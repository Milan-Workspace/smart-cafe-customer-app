package com.milan.smartcafe

import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DatabaseHelper(private val context: Context):
            SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {
    companion object {
        // Users Table
        private const val DATABASE_NAME = "SmartCafeCustomer.db"
        private const val DATABASE_VERSION = 1
        private const val TABLE_USERS = "users"
        private const val COLUMN_USER_ID = "userId"
        private const val COLUMN_FIREBASE_UID = "firebaseUid"
        private const val COLUMN_EMAIL = "email"
        private const val COLUMN_DISPLAY_NAME = "displayName"

        // MenuItems Table
        private const val TABLE_MENU_ITEMS = "menuItems"
        private const val COLUMN_MENU_ITEM_ID = "menuItemId"
        private const val COLUMN_ITEM_NAME = "itemName"
        private const val COLUMN_ITEM_DESCRIPTION = "itemDescription"
        private const val COLUMN_ITEM_PRICE = "itemPrice"
        private const val COLUMN_ITEM_CATEGORY = "itemCategory"
        private const val COLUMN_ITEM_AVAILABILITY = "itemAvailability"

        // CartItems Table
        private const val TABLE_CART_ITEMS = "cartItems"
        private const val COLUMN_CART_ITEM_ID = "cartItemId"
        private const val COLUMN_CART_USER_ID = "userId"
        private const val COLUMN_CART_MENU_ITEM_ID = "menuItemId"
        private const val COLUMN_CART_QUANTITY = "quantity"

        // Orders Table
        private const val TABLE_ORDERS = "orders"
        private const val COLUMN_ORDER_ID = "orderId"
        private const val COLUMN_ORDER_USER_ID = "userId"
        private const val COLUMN_ORDER_DATE = "orderDate"
        private const val COLUMN_ORDER_STATUS = "status"
        private const val COLUMN_ORDER_TOTAL_PRICE = "totalPrice"

        // OrderItems Table
        private const val TABLE_ORDER_ITEMS = "orderItems"
        private const val COLUMN_ORDER_ITEM_ID = "orderItemId"
        private const val COLUMN_ORDER_ITEM_ORDER_ID = "orderId"
        private const val COLUMN_ORDER_ITEM_MENU_ITEM_ID = "menuItemId"
        private const val COLUMN_ORDER_ITEM_QUANTITY = "quantity"
        private const val COLUMN_ORDER_ITEM_PRICE = "priceAtTimeOfOrder"

        // Feedback Table
        private const val TABLE_FEEDBACK = "feedback"
        private const val COLUMN_FEEDBACK_ID = "feedbackId"
        private const val COLUMN_FEEDBACK_USER_ID = "userId"
        private const val COLUMN_FEEDBACK_TARGET_ID = "targetId"
        private const val COLUMN_FEEDBACK_RATING = "rating"
        private const val COLUMN_FEEDBACK_COMMENT = "comment"
        private const val COLUMN_FEEDBACK_DATE = "feedbackDate"
    }
    override fun onCreate(db: SQLiteDatabase?) {
        val createUsersTableQuery = ("CREATE TABLE $TABLE_USERS (" +
                "$COLUMN_USER_ID INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "$COLUMN_FIREBASE_UID TEXT UNIQUE, " +
                "$COLUMN_EMAIL TEXT, " +
                "$COLUMN_DISPLAY_NAME TEXT)")

        val createMenuItemsTableQuery = ("CREATE TABLE $TABLE_MENU_ITEMS (" +
                "$COLUMN_MENU_ITEM_ID INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "$COLUMN_ITEM_NAME TEXT, " +
                "$COLUMN_ITEM_DESCRIPTION TEXT, " +
                "$COLUMN_ITEM_PRICE REAL, " +
                "$COLUMN_ITEM_CATEGORY TEXT, " +
                "$COLUMN_ITEM_AVAILABILITY INTEGER)")

        val createCartItemsTableQuery = ("CREATE TABLE $TABLE_CART_ITEMS (" +
                "$COLUMN_CART_ITEM_ID INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "$COLUMN_CART_USER_ID INTEGER, " +
                "$COLUMN_CART_MENU_ITEM_ID INTEGER, " +
                "$COLUMN_CART_QUANTITY INTEGER)")

        val createOrdersTableQuery = ("CREATE TABLE $TABLE_ORDERS (" +
                "$COLUMN_ORDER_ID INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "$COLUMN_ORDER_USER_ID INTEGER, " +
                "$COLUMN_ORDER_DATE TEXT, " +
                "$COLUMN_ORDER_STATUS TEXT, " +
                "$COLUMN_ORDER_TOTAL_PRICE REAL)")

        val createOrderItemsTableQuery = ("CREATE TABLE $TABLE_ORDER_ITEMS (" +
                "$COLUMN_ORDER_ITEM_ID INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "$COLUMN_ORDER_ITEM_ORDER_ID INTEGER, " +
                "$COLUMN_ORDER_ITEM_MENU_ITEM_ID INTEGER, " +
                "$COLUMN_ORDER_ITEM_QUANTITY INTEGER, " +
                "$COLUMN_ORDER_ITEM_PRICE REAL)")

        val createFeedbackTableQuery = ("CREATE TABLE $TABLE_FEEDBACK (" +
                "$COLUMN_FEEDBACK_ID INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "$COLUMN_FEEDBACK_USER_ID INTEGER, " +
                "$COLUMN_FEEDBACK_TARGET_ID INTEGER, " +
                "$COLUMN_FEEDBACK_RATING INTEGER, " +
                "$COLUMN_FEEDBACK_COMMENT TEXT, " +
                "$COLUMN_FEEDBACK_DATE TEXT)")

        // Other table queries here...

        // Users
        db?.execSQL(createUsersTableQuery)

        // Menu Items
        db?.execSQL(createMenuItemsTableQuery)

        // Cart
        db?.execSQL(createCartItemsTableQuery)

        // Orders
        db?.execSQL(createOrdersTableQuery)

        // Order Items
        db?.execSQL(createOrderItemsTableQuery)

        // Feedback
        db?.execSQL(createFeedbackTableQuery)
    }

    override fun onUpgrade(
        db: SQLiteDatabase?,
        oldVersion: Int,
        newVersion: Int
    ) {
        val tables = arrayOf(
            TABLE_USERS,
            TABLE_MENU_ITEMS,
            TABLE_CART_ITEMS,
            TABLE_ORDERS,
            TABLE_ORDER_ITEMS,
            TABLE_FEEDBACK,
        )

        for (table in tables) {
            db?.execSQL("DROP TABLE IF EXISTS $table")
        }

        onCreate(db)
    }

    // Insert Queries
    fun insertUser(
        firebaseUid: String,
        email: String,
        displayName: String
    ): Long {
        val values = ContentValues().apply {
            put(COLUMN_FIREBASE_UID, firebaseUid)
            put(COLUMN_EMAIL, email)
            put(COLUMN_DISPLAY_NAME, displayName)
        }

        val db = writableDatabase
        return db.insert(TABLE_USERS, null, values)
    }

    fun insertMenuItem(
        name: String,
        description: String,
        price: Double,
        category: String,
        availability: Int
    ): Long {
        val values = ContentValues().apply {
            put(COLUMN_ITEM_NAME, name)
            put(COLUMN_ITEM_DESCRIPTION, description)
            put(COLUMN_ITEM_PRICE, price)
            put(COLUMN_ITEM_CATEGORY, category)
            put(COLUMN_ITEM_AVAILABILITY, availability)
        }

        val db = writableDatabase
        return db.insert(TABLE_MENU_ITEMS, null, values)
    }

    fun insertCartItem(
        userId: Int,
        menuItemId: Int,
        quantity: Int
    ): Long {
        val values = ContentValues().apply {
            put(COLUMN_CART_USER_ID, userId)
            put(COLUMN_CART_MENU_ITEM_ID, menuItemId)
            put(COLUMN_CART_QUANTITY, quantity)
        }

        val db = writableDatabase
        return db.insert(TABLE_CART_ITEMS, null, values)
    }

    fun insertOrder(
        userId: Int,
        orderDate: String,
        status: String,
        totalPrice: Double
    ): Long {
        val values = ContentValues().apply {
            put(COLUMN_ORDER_USER_ID, userId)
            put(COLUMN_ORDER_DATE, orderDate)
            put(COLUMN_ORDER_STATUS, status)
            put(COLUMN_ORDER_TOTAL_PRICE, totalPrice)
        }

        val db = writableDatabase
        return db.insert(TABLE_ORDERS, null, values)
    }

    fun insertOrderItem(
        orderId: Int,
        menuItemId: Int,
        quantity: Int,
        priceAtTimeOfOrder: Double
    ): Long {
        val values = ContentValues().apply {
            put(COLUMN_ORDER_ITEM_ORDER_ID, orderId)
            put(COLUMN_ORDER_ITEM_MENU_ITEM_ID, menuItemId)
            put(COLUMN_ORDER_ITEM_QUANTITY, quantity)
            put(COLUMN_ORDER_ITEM_PRICE, priceAtTimeOfOrder)
        }

        val db = writableDatabase
        return db.insert(TABLE_ORDER_ITEMS, null, values)
    }

    fun insertFeedback(
        userId: Int,
        targetId: Int,
        rating: Int,
        comment: String,
        feedbackDate: String
    ): Long {
        val values = ContentValues().apply {
            put(COLUMN_FEEDBACK_USER_ID, userId)
            put(COLUMN_FEEDBACK_TARGET_ID, targetId)
            put(COLUMN_FEEDBACK_RATING, rating)
            put(COLUMN_FEEDBACK_COMMENT, comment)
            put(COLUMN_FEEDBACK_DATE, feedbackDate)
        }

        val db = writableDatabase
        return db.insert(TABLE_FEEDBACK, null, values)
    }

    // Seeding Menu Only
    fun seedMenuItemsIfEmpty() {
        val db = readableDatabase
        val cursor = db.rawQuery(
            "SELECT COUNT(*) FROM $TABLE_MENU_ITEMS",
            null
        )

        cursor.moveToFirst()
        val count = cursor.getInt(0)
        cursor.close()

        if (count == 0) {
            insertMenuItem(
            "Latte",
            "Espresso with steamed milk",
            3.50,
            "Coffee",
            1
            )

            insertMenuItem(
                "Americano",
                "Double espresso with hot water",
                2.90,
                "Coffee",
                1
            )

            insertMenuItem(
                "Cappuccino",
                "Espresso topped with milk foam",
                3.40,
                "Coffee",
                1
            )

            insertMenuItem(
                "English Breakfast Tea",
                "Traditional black tea",
                2.50,
                "Tea",
                1
            )

            insertMenuItem(
                "Green Tea",
                "Light and refreshing tea",
                2.75,
                "Tea",
                1
            )

            insertMenuItem(
                "Blueberry Muffin",
                "Freshly baked blueberry muffin",
                2.20,
                "Pastries",
                1
            )

            insertMenuItem(
                "Chocolate Cake",
                "Rich chocolate sponge cake",
                3.00,
                "Pastries",
                1
            )
        }
    }

    // Seeding Query (Testing All Tables)
//    fun seedDatabase() {
//
//        // Users
//        insertUser(
//            "UID001",
//            "milan@test.com",
//            "Milan"
//        )
//
//        insertUser(
//            "UID002",
//            "alex@test.com",
//            "Alex"
//        )
//
//        // Menu Items
//        insertMenuItem(
//            "Latte",
//            "Espresso with steamed milk",
//            3.50,
//            "Coffee",
//            1
//        )
//
//        insertMenuItem(
//            "Americano",
//            "Double espresso with hot water",
//            2.90,
//            "Coffee",
//            1
//        )
//
//        insertMenuItem(
//            "Cappuccino",
//            "Espresso topped with milk foam",
//            3.40,
//            "Coffee",
//            1
//        )
//
//        insertMenuItem(
//            "English Breakfast Tea",
//            "Traditional black tea",
//            2.50,
//            "Tea",
//            1
//        )
//
//        insertMenuItem(
//            "Green Tea",
//            "Light and refreshing tea",
//            2.75,
//            "Tea",
//            1
//        )
//
//        insertMenuItem(
//            "Blueberry Muffin",
//            "Freshly baked blueberry muffin",
//            2.20,
//            "Pastries",
//            1
//        )
//
//        insertMenuItem(
//            "Chocolate Cake",
//            "Rich chocolate sponge cake",
//            3.00,
//            "Pastries",
//            1
//        )
//
//        // Cart Items
//        insertCartItem(
//            1,
//            1,
//            2
//        )
//
//        insertCartItem(
//            1,
//            6,
//            1
//        )
//
//        // Orders
//        insertOrder(
//            1,
//            "2026-11-18 12:30:00",
//            "Completed",
//            9.20
//        )
//
//        insertOrder(
//            2,
//            "2026-11-18 14:15:00",
//            "Preparing",
//            6.30
//        )
//
//        // Order Items
//        insertOrderItem(
//            1,
//            1,
//            2,
//            3.50
//        )
//
//        insertOrderItem(
//            1,
//            6,
//            1,
//            2.20
//        )
//
//        insertOrderItem(
//            2,
//            2,
//            1,
//            2.90
//        )
//
//        insertOrderItem(
//            2,
//            7,
//            1,
//            3.40
//        )
//
//        // Feedback
//        insertFeedback(
//            1,
//            1,
//            5,
//            "Excellent coffee and fast service.",
//            "2026-11-18 13:00:00"
//        )
//
//        insertFeedback(
//            2,
//            2,
//            4,
//            "Very tasty but slightly expensive.",
//            "2026-11-18 15:00:00"
//        )
//    }

    // Retrieval Queries
    fun getMenuItemList(): ArrayList<String> {
        val menuItems = ArrayList<String>()
        val db = readableDatabase

        val cursor = db.query(
            TABLE_MENU_ITEMS,
            null,
            null,
            null,
            null,
            null,
            COLUMN_ITEM_NAME
        )

        while (cursor.moveToNext()) {
            val name = cursor.getString(
                cursor.getColumnIndexOrThrow(COLUMN_ITEM_NAME)
            )

            val price = cursor.getDouble(
                cursor.getColumnIndexOrThrow(COLUMN_ITEM_PRICE)
            )

            menuItems.add("$name - £${"%.2f".format(price)}")
        }

        cursor.close()
        return menuItems
    }

    fun getMenuItemsByCategory(category: String): ArrayList<String> {
        val menuItems = ArrayList<String>()
        val db = readableDatabase

        val cursor = db.query(
            TABLE_MENU_ITEMS,
            null,
            "$COLUMN_ITEM_CATEGORY = ?",
            arrayOf(category),
            null,
            null,
            COLUMN_ITEM_NAME
        )

        while (cursor.moveToNext()) {
            val name = cursor.getString(
                cursor.getColumnIndexOrThrow(COLUMN_ITEM_NAME)
            )

            val price = cursor.getDouble(
                cursor.getColumnIndexOrThrow(COLUMN_ITEM_PRICE)
            )

            menuItems.add(
                "$name - £${"%.2f".format(price)}"
            )
        }

        cursor.close()
        return menuItems
    }

    fun getCartItems(userId: Int): ArrayList<String> {
        val cartItems = ArrayList<String>()
        val db = readableDatabase

        val cursor = db.query(
            TABLE_CART_ITEMS,
            null,
            "$COLUMN_CART_USER_ID = ?",
            arrayOf(userId.toString()),
            null,
            null,
            null
        )

        while (cursor.moveToNext()) {
            val menuItemId = cursor.getInt(
                cursor.getColumnIndexOrThrow(COLUMN_CART_MENU_ITEM_ID)
            )

            val quantity = cursor.getInt(
                cursor.getColumnIndexOrThrow(COLUMN_CART_QUANTITY)
            )

            cartItems.add(
                "Menu Item ID: $menuItemId x$quantity"
            )
        }

        cursor.close()
        return cartItems
    }

    fun getUserByFirebaseUid(firebaseUid: String): ArrayList<String> {
        val users = ArrayList<String>()
        val db = readableDatabase

        val cursor = db.query(
            TABLE_USERS,
            null,
            "$COLUMN_FIREBASE_UID = ?",
            arrayOf(firebaseUid),
            null,
            null,
            null
        )

        while (cursor.moveToNext()) {
            val displayName = cursor.getString(
                cursor.getColumnIndexOrThrow(COLUMN_DISPLAY_NAME)
            )

            val email = cursor.getString(
                cursor.getColumnIndexOrThrow(COLUMN_EMAIL)
            )

            users.add(
                "$displayName ($email)"
            )
        }

        cursor.close()
        return users
    }

    fun getOrderHistory(userId: Int): ArrayList<String> {
        val orders = ArrayList<String>()
        val db = readableDatabase

        val cursor = db.query(
            TABLE_ORDERS,
            null,
            "$COLUMN_ORDER_USER_ID = ?",
            arrayOf(userId.toString()),
            null,
            null,
            "$COLUMN_ORDER_DATE DESC"
        )

        while (cursor.moveToNext()) {
            val orderId = cursor.getInt(
                cursor.getColumnIndexOrThrow(COLUMN_ORDER_ID)
            )

            val status = cursor.getString(
                cursor.getColumnIndexOrThrow(COLUMN_ORDER_STATUS)
            )

            val total = cursor.getDouble(
                cursor.getColumnIndexOrThrow(COLUMN_ORDER_TOTAL_PRICE)
            )

            orders.add(
                "Order #$orderId - $status - £${"%.2f".format(total)}"
            )
        }

        cursor.close()
        return orders
    }

    fun getOrder(orderId: Int): ArrayList<String> {
        val order = ArrayList<String>()
        val db = readableDatabase

        val cursor = db.query(
            TABLE_ORDERS,
            null,
            "$COLUMN_ORDER_ID = ?",
            arrayOf(orderId.toString()),
            null,
            null,
            null
        )

        while (cursor.moveToNext()) {
            val status = cursor.getString(
                cursor.getColumnIndexOrThrow(COLUMN_ORDER_STATUS)
            )

            val total = cursor.getDouble(
                cursor.getColumnIndexOrThrow(COLUMN_ORDER_TOTAL_PRICE)
            )

            order.add(
                "Status: $status - £${"%.2f".format(total)}"
            )
        }

        cursor.close()
        return order
    }

    fun getOrderItems(orderId: Int): ArrayList<String> {
        val orderItems = ArrayList<String>()
        val db = readableDatabase

        val cursor = db.query(
            TABLE_ORDER_ITEMS,
            null,
            "$COLUMN_ORDER_ITEM_ORDER_ID = ?",
            arrayOf(orderId.toString()),
            null,
            null,
            null
        )

        while (cursor.moveToNext()) {
            val menuItemId = cursor.getInt(
                cursor.getColumnIndexOrThrow(COLUMN_ORDER_ITEM_MENU_ITEM_ID)
            )

            val quantity = cursor.getInt(
                cursor.getColumnIndexOrThrow(COLUMN_ORDER_ITEM_QUANTITY)
            )

            val price = cursor.getDouble(
                cursor.getColumnIndexOrThrow(COLUMN_ORDER_ITEM_PRICE)
            )

            orderItems.add(
                "Item $menuItemId x$quantity - £${"%.2f".format(price)}"
            )
        }

        cursor.close()
        return orderItems
    }
}