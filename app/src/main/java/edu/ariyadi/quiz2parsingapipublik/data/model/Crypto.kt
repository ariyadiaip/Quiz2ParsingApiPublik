package edu.ariyadi.quiz2parsingapipublik.data.model

import com.google.gson.annotations.SerializedName

data class Crypto(
    @field:SerializedName("id")
    val id: String,
    @field:SerializedName("name")
    val name: String,
    @field:SerializedName("symbol")
    val symbol: String,
    @field:SerializedName("image")
    val image: String,
    @field:SerializedName("current_price")
    val currentPrice: Double
)