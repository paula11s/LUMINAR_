package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.StoreRepository
import com.example.ui.state.LuminarViewModel
import com.example.ui.theme.LuminarTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val repository = StoreRepository(applicationContext)
        setContent {
            LuminarTheme {
                val viewModel: LuminarViewModel = viewModel(
                    factory = LuminarViewModel.Factory(repository)
                )
                LuminarApp(viewModel = viewModel)
            }
        }
    }
}
