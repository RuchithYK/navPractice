package com.example.navpractice.model

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class OrderViewModel: ViewModel(){

    private val _uiState = MutableStateFlow(OrderUiState())

    val uiState: StateFlow<OrderUiState> = _uiState.asStateFlow()



    fun reset(){
        _uiState.update { state ->  state.copy(quantity = 0, food = "", price = 0, dessert = "")}
    }

    init {
        reset()
    }

}
