package com.intuit.catapp.data

import androidx.room.Entity
import com.google.gson.annotations.SerializedName

data class Breed(
    @SerializedName("id") val id: String,
    @SerializedName("name") val name: String,
    @SerializedName("reference_image_id") val referenceImageId: String
) {
    fun getImageUrl(): String {
        return "https://cdn2.thecatapi.com/images/${referenceImageId}.jpg"
    }
}
