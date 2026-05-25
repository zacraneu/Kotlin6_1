package com.example.pracc6_1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.pracc6_1.presentation.ui.theme.Pracc6_1Theme
import com.example.pracc6_1.data.remote.PhotoApi
import com.example.pracc6_1.data.repository.PhotoRepositoryImpl
import com.example.pracc6_1.domain.usecase.GetPhotosUseCase
import com.example.pracc6_1.presentation.navigation.Screen
import com.example.pracc6_1.presentation.ui.screen.PhotoDetailScreen
import com.example.pracc6_1.presentation.ui.screen.PhotoListScreen
import com.example.pracc6_1.presentation.viewmodel.PhotoDetailViewModel
import com.example.pracc6_1.presentation.viewmodel.PhotoListViewModel
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Setup Retrofit with logging
        val loggingInterceptor = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }

        val okHttpClient = OkHttpClient.Builder()
            .addInterceptor(loggingInterceptor)
            .build()

        val retrofit = Retrofit.Builder()
            .baseUrl("https://picsum.photos/")
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        val api = retrofit.create(PhotoApi::class.java)
        val repository = PhotoRepositoryImpl(api)
        val getPhotosUseCase = GetPhotosUseCase(repository)

        setContent {
            Pracc6_1Theme() {
                val currentScreen = remember { mutableStateOf<Screen>(Screen.PhotoList) }
                val detailViewModel = viewModel { PhotoDetailViewModel() }
                val listViewModel = viewModel { PhotoListViewModel(getPhotosUseCase) }

                when (val screen = currentScreen.value) {
                    Screen.PhotoList -> {
                        PhotoListScreen(
                            viewModel = listViewModel,
                            onPhotoClick = { photo ->
                                detailViewModel.setPhoto(photo)
                                currentScreen.value = Screen.PhotoDetail(photo)
                            }
                        )
                    }
                    is Screen.PhotoDetail -> {
                        PhotoDetailScreen(
                            photo = screen.photo,
                            onBackClick = { currentScreen.value = Screen.PhotoList }
                        )
                    }
                }
            }
        }
    }
}