package com.nodenote.app.domain.usecase.folder

import com.nodenote.app.domain.model.Folder
import com.nodenote.app.domain.repository.FolderRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetChildFoldersUseCase @Inject constructor(
    private val folderRepository: FolderRepository
) {
    operator fun invoke(parentId: Long): Flow<List<Folder>> {
        return folderRepository.getChildFolders(parentId)
    }
}
