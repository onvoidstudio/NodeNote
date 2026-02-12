package com.nodenote.app.ui.home

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nodenote.app.domain.model.Folder
import com.nodenote.app.domain.usecase.folder.CreateFolderUseCase
import com.nodenote.app.domain.usecase.folder.DeleteFolderUseCase
import com.nodenote.app.domain.usecase.folder.GetChildFoldersUseCase
import com.nodenote.app.domain.usecase.folder.GetRootFoldersUseCase
import com.nodenote.app.domain.usecase.folder.UpdateFolderUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class HomeUiState(
    val folders: List<Folder> = emptyList(),
    val currentParentId: Long? = null,
    val navigationStack: List<Long> = emptyList(),
    val isLoading: Boolean = false
)

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getRootFoldersUseCase: GetRootFoldersUseCase,
    private val getChildFoldersUseCase: GetChildFoldersUseCase,
    private val createFolderUseCase: CreateFolderUseCase,
    private val updateFolderUseCase: UpdateFolderUseCase,
    private val deleteFolderUseCase: DeleteFolderUseCase
) : ViewModel() {

    companion object {
        private const val TAG = "HomeViewModel"
    }

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        Log.d(TAG, "init: ViewModel 초기화")
        loadRootFolders()
    }

    private fun loadRootFolders() {
        Log.d(TAG, "loadRootFolders: 루트 폴더 로드 시작")
        viewModelScope.launch {
            getRootFoldersUseCase().collect { folders ->
                Log.d(TAG, "loadRootFolders: ${folders.size}개 폴더 로드됨")
                _uiState.value = _uiState.value.copy(
                    folders = folders,
                    currentParentId = null,
                    isLoading = false
                )
            }
        }
    }

    fun navigateToFolder(folderId: Long) {
        Log.d(TAG, "navigateToFolder: folderId=$folderId")
        val currentStack = _uiState.value.navigationStack.toMutableList()
        _uiState.value.currentParentId?.let { currentStack.add(it) }
            ?: currentStack.clear()

        viewModelScope.launch {
            getChildFoldersUseCase(folderId).collect { folders ->
                Log.d(TAG, "navigateToFolder: ${folders.size}개 하위 폴더")
                _uiState.value = _uiState.value.copy(
                    folders = folders,
                    currentParentId = folderId,
                    navigationStack = currentStack
                )
            }
        }
    }

    fun navigateBack(): Boolean {
        val stack = _uiState.value.navigationStack
        Log.d(TAG, "navigateBack: stack size=${stack.size}")

        if (_uiState.value.currentParentId == null) {
            Log.d(TAG, "navigateBack: 이미 루트, 뒤로가기 불가")
            return false
        }

        if (stack.isEmpty()) {
            loadRootFolders()
        } else {
            val parentId = stack.last()
            val newStack = stack.dropLast(1)
            viewModelScope.launch {
                getChildFoldersUseCase(parentId).collect { folders ->
                    _uiState.value = _uiState.value.copy(
                        folders = folders,
                        currentParentId = parentId,
                        navigationStack = newStack
                    )
                }
            }
        }
        return true
    }

    fun createFolder(name: String) {
        Log.d(TAG, "createFolder: name=$name, parentId=${_uiState.value.currentParentId}")
        viewModelScope.launch {
            val folder = Folder(
                name = name,
                parentId = _uiState.value.currentParentId
            )
            val id = createFolderUseCase(folder)
            Log.d(TAG, "createFolder: 생성 완료 id=$id")
        }
    }

    fun updateFolder(folder: Folder, newName: String) {
        Log.d(TAG, "updateFolder: id=${folder.id}, newName=$newName")
        viewModelScope.launch {
            updateFolderUseCase(folder.copy(name = newName, updatedAt = System.currentTimeMillis()))
        }
    }

    fun deleteFolder(folder: Folder) {
        Log.d(TAG, "deleteFolder: id=${folder.id}, name=${folder.name}")
        viewModelScope.launch {
            deleteFolderUseCase(folder)
        }
    }
}
