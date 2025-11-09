package com.example.dessertclicker.ui

import com.example.dessertclicker.data.Datasource

data class GameUiState(
    val revenue: Int = 0,
    val dessertsSold: Int = 0,
    val currentDessertIndex: Int = 0
)