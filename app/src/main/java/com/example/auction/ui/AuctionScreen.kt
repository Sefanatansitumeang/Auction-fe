
package com.example.auction.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import com.example.auction.viewmodel.AuctionViewModel

@Composable
fun AuctionScreen(vm: AuctionViewModel) {
    LaunchedEffect(Unit) { vm.load() }

    val data = vm.auctions.value

    LazyColumn {
        items(data) {
            Column {
                Text(it.title)
                Text("Rp " + it.price)
            }
        }
    }
}
