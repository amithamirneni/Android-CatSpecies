package com.intuit.catapp.room

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.intuit.catapp.data.Breed
import androidx.room.OnConflictStrategy

@Dao
interface BreedsDao {
    @Query("SELECT * FROM breedsdb")
    suspend fun getAllBreeds(): List<Breedentity>
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBreeds(breeds: List<Breedentity>)

}