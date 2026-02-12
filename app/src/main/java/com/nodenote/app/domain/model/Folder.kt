package com.nodenote.app.domain.model

data class Folder(
    val id: Long = 0,
    val parentId: Long? = null,
    val name: String,
    val color: String? = null,
    val icon: String? = null,
    val isLocked: Boolean = false,
    val sortOrder: Int = 0,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)
