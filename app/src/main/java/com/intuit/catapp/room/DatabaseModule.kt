package com.intuit.catapp.room

import android.content.Context
import androidx.room.Room
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): BreedDatabase {
        return Room.databaseBuilder(
            context,
            BreedDatabase::class.java,
            "breedsdb"
        ).build()
    }

    @Provides
    fun provideBreedsDao(db: BreedDatabase): BreedsDao {
        return db.createBreedsDao()
    }
}