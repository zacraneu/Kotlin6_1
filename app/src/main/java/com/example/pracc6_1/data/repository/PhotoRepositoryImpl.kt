package com.example.pracc6_1.data.repository

import com.example.pracc6_1.data.remote.PhotoApi
import com.example.pracc6_1.data.remote.PhotoDto
import com.example.pracc6_1.domain.model.Photo
import com.example.pracc6_1.domain.repository.PhotoRepository

class PhotoRepositoryImpl(private val api: PhotoApi) : PhotoRepository {
    override suspend fun getPhotos(page: Int, limit: Int): List<Photo> {
        return api.getPhotos(page, limit).map { it.toPhoto() }
    }
}

private fun PhotoDto.toPhoto() = Photo(
    id = id,
    author = author,
    width = width,
    height = height,
    url = url,
    downloadUrl = downloadUrl
)