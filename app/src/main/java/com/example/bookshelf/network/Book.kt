package com.example.bookshelf.network

import kotlinx.serialization.Serializable

@Serializable
data class Book(
    val id: String,
    val volumeInfo: VolumeInfo
)

@Serializable
data class VolumeInfo(
    val title: String,
    val imageLinks: ImageLinks?
)

@Serializable
data class ImageLinks(
    val thumbnail: String?
)
