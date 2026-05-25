package com.example.pracc6_1.presentation.navigation

import com.example.pracc6_1.domain.model.Photo

sealed class Screen {
    object PhotoList : Screen()
    data class PhotoDetail(val photo: Photo) : Screen()
}