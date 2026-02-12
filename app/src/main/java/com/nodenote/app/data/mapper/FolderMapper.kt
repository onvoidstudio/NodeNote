package com.nodenote.app.data.mapper

import com.nodenote.app.data.local.entity.FolderEntity
import com.nodenote.app.domain.model.Folder

fun FolderEntity.toDomain(): Folder {
    return Folder(
        id = id,
        parentId = parentId,
        name = name,
        color = color,
        icon = icon,
        isLocked = isLocked,
        sortOrder = sortOrder,
        createdAt = createdAt,
        updatedAt = updatedAt
    )
}

fun Folder.toEntity(): FolderEntity {
    return FolderEntity(
        id = id,
        parentId = parentId,
        name = name,
        color = color,
        icon = icon,
        isLocked = isLocked,
        sortOrder = sortOrder,
        createdAt = createdAt,
        updatedAt = updatedAt
    )
}
