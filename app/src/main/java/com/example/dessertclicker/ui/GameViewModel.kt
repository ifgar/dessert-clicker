package com.example.dessertclicker.ui

import android.provider.ContactsContract
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.dessertclicker.data.Datasource
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class GameViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(GameUiState())
    val uiState: StateFlow<GameUiState> = _uiState.asStateFlow()


    fun getCurrentDessertPrice(): Int {
        val currentIndex = _uiState.value.currentDessertIndex
        return Datasource.dessertList[currentIndex].price
    }

    fun getCurrentDessertImageId(): Int {
        val currentIndex = _uiState.value.currentDessertIndex
        return Datasource.dessertList[currentIndex].imageId
    }
}
