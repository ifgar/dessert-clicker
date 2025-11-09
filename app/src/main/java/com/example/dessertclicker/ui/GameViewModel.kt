package com.example.dessertclicker.ui

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.provider.ContactsContract
import android.widget.Toast
import androidx.compose.runtime.currentRecomposeScope
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.core.content.ContextCompat
import androidx.lifecycle.ViewModel
import com.example.dessertclicker.R
import com.example.dessertclicker.data.Datasource
import com.example.dessertclicker.model.Dessert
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

    fun onDessertClicked() {
        //Update revenue
        val newRevenue = _uiState.value.revenue + getCurrentDessertPrice()
        val dessertsSold = _uiState.value.dessertsSold +1

        _uiState.update { currentState ->
            currentState.copy(
                revenue = newRevenue,
                dessertsSold = dessertsSold
            )
        }

        determineDessertToShow()

    }

    fun determineDessertToShow(): Dessert {
        var dessertToShow = Datasource.dessertList.first()
        val dessertsSold = _uiState.value.dessertsSold
        val desserts = Datasource.dessertList

        for (dessert in desserts) {
            if (dessertsSold >= dessert.startProductionAmount) {
                dessertToShow = dessert
            } else {
                // The list of desserts is sorted by startProductionAmount. As you sell more desserts,
                // you'll start producing more expensive desserts as determined by startProductionAmount
                // We know to break as soon as we see a dessert who's "startProductionAmount" is greater
                // than the amount sold.
                break
            }
        }

        _uiState.update { currentState ->
            currentState.copy(
                currentDessertIndex = desserts.indexOf(dessertToShow)
            )
        }

        return dessertToShow
    }

    fun shareSoldDessertsInformation(intentContext: Context) {
        val dessertsSold = _uiState.value.dessertsSold
        val revenue = _uiState.value.revenue
        val sendIntent = Intent().apply {
            action = Intent.ACTION_SEND
            putExtra(
                Intent.EXTRA_TEXT,
                intentContext.getString(R.string.share_text, dessertsSold, revenue)
            )
            type = "text/plain"
        }

        val shareIntent = Intent.createChooser(sendIntent, null)

        try {
            ContextCompat.startActivity(intentContext, shareIntent, null)
        } catch (e: ActivityNotFoundException) {
            Toast.makeText(
                intentContext,
                intentContext.getString(R.string.sharing_not_available),
                Toast.LENGTH_LONG
            ).show()
        }
    }
}
