package com.nodenote.app.data.local.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.nodenote.app.data.local.entity.FolderEntity
import com.nodenote.app.data.local.entity.NoteEntity

@Database(
    entities = [
        FolderEntity::class,
        NoteEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class NodeNoteDatabase : RoomDatabase() {
    abstract fun folderDao(): FolderDao
    abstract fun noteDao(): NoteDao
}
