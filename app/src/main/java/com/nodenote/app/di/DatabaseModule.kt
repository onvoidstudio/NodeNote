package com.nodenote.app.di

import android.content.Context
import androidx.room.Room
import com.nodenote.app.data.local.db.FolderDao
import com.nodenote.app.data.local.db.NodeNoteDatabase
import com.nodenote.app.data.local.db.NoteDao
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
    fun provideDatabase(@ApplicationContext context: Context): NodeNoteDatabase {
        return Room.databaseBuilder(
            context,
            NodeNoteDatabase::class.java,
            "nodenote.db"
        ).build()
    }

    @Provides
    fun provideFolderDao(database: NodeNoteDatabase): FolderDao {
        return database.folderDao()
    }

    @Provides
    fun provideNoteDao(database: NodeNoteDatabase): NoteDao {
        return database.noteDao()
    }
}
