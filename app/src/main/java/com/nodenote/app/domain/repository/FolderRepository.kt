package com.nodenote.app.domain.repository

import com.nodenote.app.domain.model.Folder
import kotlinx.coroutines.flow.Flow

interface FolderRepository {

    fun getRootFolders(): Flow<List<Folder>>

    fun getChildFolders(parentId: Long): Flow<List<Folder>>

    suspend fun getFolderById(id: Long): Folder?

    suspend fun createFolder(folder: Folder): Long

    suspend fun updateFolder(folder: Folder)

    suspend fun deleteFolder(folder: Folder)
}
