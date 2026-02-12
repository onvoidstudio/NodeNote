package com.nodenote.app

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.nodenote.app.ui.home.HomeScreen
import com.nodenote.app.ui.theme.NodeNoteTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    companion object {
        private const val TAG = "MainActivity"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(TAG, "onCreate: 앱 시작")
        enableEdgeToEdge()
        setContent {
            NodeNoteTheme {
                HomeScreen()
            }
        }
    }
}
