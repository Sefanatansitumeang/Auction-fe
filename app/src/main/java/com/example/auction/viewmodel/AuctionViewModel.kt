
package com.example.auction.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.auction.model.Auction
import com.example.auction.repository.AuctionRepository
import kotlinx.coroutines.launch

class AuctionViewModel : ViewModel() {
    private val repo = AuctionRepository()
    var auctions = mutableStateOf<List<Auction>>(emptyList())

    fun load() {
        viewModelScope.launch {
            auctions.value = repo.getAuctions()
        }
    }
}
