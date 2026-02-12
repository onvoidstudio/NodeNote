package com.nodenote.app.domain.usecase.folder

import com.nodenote.app.domain.model.Folder
import com.nodenote.app.domain.repository.FolderRepository
import javax.inject.Inject

class CreateFolderUseCase @Inject constructor(
    private val folderRepository: FolderRepository
) {
    suspend operator fun invoke(folder: Folder): Long {
        return folderRepository.createFolder(folder)
    }
}
