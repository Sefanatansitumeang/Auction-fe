
package com.example.auction

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.auction.ui.AuctionScreen
import com.example.auction.viewmodel.AuctionViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val vm = AuctionViewModel()
        setContent {
            AuctionScreen(vm)
        }
    }
}
