package com.uilover.project290

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.uilover.project290.ui.navigation.FinancialClarityApp
import com.uilover.project290.ui.theme.FinancialClarityTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FinancialClarityTheme {
                FinancialClarityApp()
            }
        }
    }
}