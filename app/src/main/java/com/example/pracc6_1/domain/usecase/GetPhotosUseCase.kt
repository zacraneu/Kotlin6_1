package com.example.pracc6_1.domain.usecase

import com.example.pracc6_1.domain.model.Photo
import com.example.pracc6_1.domain.repository.PhotoRepository

class GetPhotosUseCase(private val repository: PhotoRepository) {
    suspend operator fun invoke(page: Int = 1, limit: Int = 30): List<Photo> {
        return repository.getPhotos(page, limit)
    }
}