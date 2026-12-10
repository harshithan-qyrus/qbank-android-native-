package com.qyrus.qbank.android

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.qyrus.qbank.android.ui.navigation.QBankNavGraph
import com.qyrus.qbank.android.ui.theme.QBankTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            QBankTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    QBankNavGraph()
                }
            }
        }
    }
}
