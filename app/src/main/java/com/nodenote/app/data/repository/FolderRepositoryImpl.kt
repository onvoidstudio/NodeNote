package com.nodenote.app.data.repository

import android.util.Log
import com.nodenote.app.data.local.db.FolderDao
import com.nodenote.app.data.mapper.toDomain
import com.nodenote.app.data.mapper.toEntity
import com.nodenote.app.domain.model.Folder
import com.nodenote.app.domain.repository.FolderRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class FolderRepositoryImpl @Inject constructor(
    private val folderDao: FolderDao
) : FolderRepository {

    companion object {
        private const val TAG = "FolderRepositoryImpl"
    }

    override fun getRootFolders(): Flow<List<Folder>> {
        Log.d(TAG, "getRootFolders: 루트 폴더 목록 조회")
        return folderDao.getRootFolders().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override fun getChildFolders(parentId: Long): Flow<List<Folder>> {
        Log.d(TAG, "getChildFolders: parentId=$parentId 하위 폴더 조회")
        return folderDao.getChildFolders(parentId).map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override suspend fun getFolderById(id: Long): Folder? {
        Log.d(TAG, "getFolderById: id=$id")
        return folderDao.getFolderById(id)?.toDomain()
    }

    override suspend fun createFolder(folder: Folder): Long {
        Log.d(TAG, "createFolder: name=${folder.name}, parentId=${folder.parentId}")
        val id = folderDao.insertFolder(folder.toEntity())
        Log.d(TAG, "createFolder: 생성 완료 id=$id")
        return id
    }

    override suspend fun updateFolder(folder: Folder) {
        Log.d(TAG, "updateFolder: id=${folder.id}, name=${folder.name}")
        folderDao.updateFolder(folder.toEntity())
    }

    override suspend fun deleteFolder(folder: Folder) {
        Log.d(TAG, "deleteFolder: id=${folder.id}, name=${folder.name}")
        folderDao.deleteFolder(folder.toEntity())
    }
}
