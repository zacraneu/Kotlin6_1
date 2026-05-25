package com.example.pracc6_1.domain.repository

import com.example.pracc6_1.domain.model.Photo

interface PhotoRepository {
    suspend fun getPhotos(page: Int = 1, limit: Int = 30): List<Photo>
}