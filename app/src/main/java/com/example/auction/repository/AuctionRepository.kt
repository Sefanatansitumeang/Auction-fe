
package com.example.auction.repository

import com.example.auction.network.RetrofitClient

class AuctionRepository {
    suspend fun getAuctions() = RetrofitClient.api.getAuctions()
}
