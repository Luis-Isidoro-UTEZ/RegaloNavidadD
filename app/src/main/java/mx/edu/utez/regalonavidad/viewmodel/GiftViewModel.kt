package mx.edu.utez.regalonavidad.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class GiftViewModel: ViewModel() {

    private val _isWrapped = MutableStateFlow(true)
    val isWrapped = _isWrapped.asStateFlow()

    fun abrirRegalo() {
        _isWrapped.value = false
    }
    fun envolverRegalo() {
        _isWrapped.value = true
    }
}