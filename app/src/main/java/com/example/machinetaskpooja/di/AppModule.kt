package com.example.machinetaskpooja.di

import android.content.Context
import androidx.room.Room
import com.example.machinetaskpooja.data.local.AppDatabase
import com.example.machinetaskpooja.data.local.MarkerDao
import com.example.machinetaskpooja.data.repository.MarkerRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "marker_db"
        ).build()
    }

    @Provides
    fun provideMarkerDao(db: AppDatabase): MarkerDao {
        return db.markerDao()
    }

    @Provides
    @Singleton
    fun provideRepository(dao: MarkerDao): MarkerRepository {
        return MarkerRepository(dao)
    }
}