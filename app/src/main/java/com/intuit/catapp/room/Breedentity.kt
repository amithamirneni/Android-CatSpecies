package com.intuit.catapp.room

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "breedsdb")
data class Breedentity(
    @PrimaryKey(autoGenerate = true) val primaryKey: Int = 0, val no: Int,
    @ColumnInfo(name = "id") val id: String,
    @ColumnInfo(name = "name")val name: String,
    @ColumnInfo(name="reference_image_id")val reference_image_id: String
)
