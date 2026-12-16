package com.mushiraw.yemetal

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import com.mushiraw.yemetal.data.ContentRepository
import com.mushiraw.yemetal.ui.MainAppScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val repository = ContentRepository(this)
        val appData = repository.loadAppContent()
        setContent {
            MaterialTheme {
                MainAppScreen(appData = appData)
            }
        }
    }
}
