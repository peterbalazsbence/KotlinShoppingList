package com.example.kotlinshoppinglist

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.kotlinshoppinglist.data.AppDatabase
import com.example.kotlinshoppinglist.data.ShoppingRepository
import com.example.kotlinshoppinglist.ui.ShoppingScreen
import com.example.kotlinshoppinglist.ui.ShoppingViewModel
import com.example.kotlinshoppinglist.ui.ShoppingViewModelFactory
import com.example.kotlinshoppinglist.ui.theme.KotlinShoppingListTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            KotlinShoppingListTheme {

                val db = AppDatabase.getInstance(this)
                val repo = ShoppingRepository(db.shoppingDao())
                val factory = ShoppingViewModelFactory(repo)
                val vm: ShoppingViewModel = viewModel(factory = factory)

                ShoppingScreen(vm)
            }
        }
    }
}
