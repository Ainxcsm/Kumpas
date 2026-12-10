
package com.kumpas.mobile

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.kumpas.mobile.ui.theme.KumpasTheme
import com.kumpas.mobile.ui.navigation.KumpasApp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            KumpasTheme {
                KumpasApp()
            }
        }
    }
}
