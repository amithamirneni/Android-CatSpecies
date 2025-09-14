package com.intuit.catapp.room

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent



@Database(entities = [Breedentity::class], version = 1)
abstract class BreedDatabase: RoomDatabase() {
    abstract fun createBreedsDao(): BreedsDao

    /*companion object {
        private var instance: BreedDatabase? = null
        @Provides
        fun getdb(context: Context): BreedDatabase {
            if (instance == null) {
                synchronized(this) {
                    instance = Room.databaseBuilder(
                        context.applicationContext,
                        BreedDatabase::class.java,
                        "breedsdb"
                    ).build()
                }
            }
            return instance!!
        }
    }*/
}