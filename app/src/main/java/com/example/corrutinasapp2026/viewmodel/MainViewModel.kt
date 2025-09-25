package com.example.corrutinasapp2026.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class MainViewModel : ViewModel(){
    var resultState by mutableStateOf("")
        private set
    var countTime1 by mutableStateOf(0)
        private set
    var countTime2 by mutableStateOf(0)
        private set
    private var job1: Job? = null
    private var job2: Job? = null

    fun startCounters() {
        job1 = viewModelScope.launch {
            for (i in 1..5) {
                delay(1000)
                countTime1 = i
            }
        }

        job2 = viewModelScope.launch {
            job1?.join() // Synchronize with the first counter
            for (i in 1..10) {
                delay(1000)
                countTime2 = i
            }
        }
    }

    fun cancelCounters() {
        job1?.cancel()
        job2?.cancel()
    }

    fun fetchData() {
        startCounters() // Iniciar contadores al realizar la consulta
        viewModelScope.launch {
            delay(5000)
            resultState = "Respuesta de la API"
        }
    }

}