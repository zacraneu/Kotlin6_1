package com.example.pracc6_1.presentation.viewmodel

import androidx.lifecycle.ViewModel
import com.example.pracc6_1.domain.model.Photo

class PhotoDetailViewModel : ViewModel() {
    private var selectedPhoto: Photo? = null

    fun setPhoto(photo: Photo) {
        selectedPhoto = photo
    }

    fun getPhoto(): Photo? = selectedPhoto
}