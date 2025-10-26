package com.practice.newstrace

import retrofit2.Call
import retrofit2.http.*

data class ScrapeRequest(val url: String)
data class ScrapeResponse(val journalists: List<String>?)

interface ApiService {

    @POST("scrape")
    fun scrapeUrl(@Body request: ScrapeRequest): Call<ScrapeResponse>

    @GET("get_data")
    suspend fun getData(
        @Query("url") url: String?,
        @Query("limit") limit: Int = 5
    ): ApiResponse
}
