package com.milan.smartcafe

import android.content.ContentValues
import android.content.Context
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
        val createTableQuery = ("CREATE TABLE $TABLE_USERS (" +
                "$COLUMN_USER_ID INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "$COLUMN_FIREBASE_UID TEXT UNIQUE, " +
                "$COLUMN_EMAIL TEXT, " +
                "$COLUMN_DISPLAY_NAME TEXT)")
        db?.execSQL(createTableQuery)


        val createMenuItemsTableQuery = ("CREATE TABLE $TABLE_MENU_ITEMS (" +
                "$COLUMN_MENU_ITEM_ID INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "$COLUMN_ITEM_NAME TEXT, " +
                "$COLUMN_ITEM_DESCRIPTION TEXT, " +
                "$COLUMN_ITEM_PRICE REAL, " +
                "$COLUMN_ITEM_CATEGORY TEXT, " +
                "$COLUMN_ITEM_AVAILABILITY INTEGER)")
        db?.execSQL(createMenuItemsTableQuery)

        val createCartItemsTableQuery = ("CREATE TABLE $TABLE_CART_ITEMS (" +
                "$COLUMN_CART_ITEM_ID INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "$COLUMN_CART_USER_ID INTEGER, " +
                "$COLUMN_CART_MENU_ITEM_ID INTEGER, " +
                "$COLUMN_CART_QUANTITY INTEGER)")
        db?.execSQL(createCartItemsTableQuery)

        val createOrdersTableQuery = ("CREATE TABLE $TABLE_ORDERS (" +
                "$COLUMN_ORDER_ID INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "$COLUMN_ORDER_USER_ID INTEGER, " +
                "$COLUMN_ORDER_DATE TEXT, " +
                "$COLUMN_ORDER_STATUS TEXT, " +
                "$COLUMN_ORDER_TOTAL_PRICE REAL)")
        db?.execSQL(createOrdersTableQuery)

        val createOrderItemsTableQuery = ("CREATE TABLE $TABLE_ORDER_ITEMS (" +
                "$COLUMN_ORDER_ITEM_ID INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "$COLUMN_ORDER_ITEM_ORDER_ID INTEGER, " +
                "$COLUMN_ORDER_ITEM_MENU_ITEM_ID INTEGER, " +
                "$COLUMN_ORDER_ITEM_QUANTITY INTEGER, " +
                "$COLUMN_ORDER_ITEM_PRICE REAL)")
        db?.execSQL(createOrderItemsTableQuery)

        val createFeedbackTableQuery = ("CREATE TABLE $TABLE_FEEDBACK (" +
                "$COLUMN_FEEDBACK_ID INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "$COLUMN_FEEDBACK_USER_ID INTEGER, " +
                "$COLUMN_FEEDBACK_TARGET_ID INTEGER, " +
                "$COLUMN_FEEDBACK_RATING INTEGER, " +
                "$COLUMN_FEEDBACK_COMMENT TEXT, " +
                "$COLUMN_FEEDBACK_DATE TEXT)")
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

    fun insertUser(firebaseUid: String, email: String, displayName: String): Long {
        val values = ContentValues().apply {
            put(COLUMN_FIREBASE_UID, firebaseUid)
            put(COLUMN_EMAIL, email)
            put(COLUMN_DISPLAY_NAME, displayName)
        }

        val db = writableDatabase
        return db.insert(TABLE_USERS, null, values)
    }

    fun readUser(email: String, displayName: String): Boolean {
        val db = readableDatabase
        val selection = "$COLUMN_EMAIL = ? AND $COLUMN_DISPLAY_NAME = ?"
        val selectionArgs = arrayOf(email, displayName)
        val cursor = db.query(TABLE_USERS, null, selection, selectionArgs, null, null, null)

        val userExists = cursor.count > 0
        cursor.close()
        return userExists
    }
}