
package com.example.auction.network

import com.example.auction.model.Auction
import retrofit2.http.GET

interface ApiService {
    @GET("auctions")
    suspend fun getAuctions(): List<Auction>
}
