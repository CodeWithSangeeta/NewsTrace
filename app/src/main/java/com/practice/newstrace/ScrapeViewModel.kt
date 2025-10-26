package com.practice.newstrace

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.appdistribution.gradle.ApiService
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow


class ScrapeViewModel : ViewModel() {

    private val _response = MutableStateFlow<ApiResponse?>(null)
    val response: StateFlow<ApiResponse?> = _response

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    fun fetchJournalists(siteName: String) {
        // Convert "The Hindu" → "https://www.thehindu.com"
        val formattedName = siteName.lowercase().replace(" ", "")
        val fullUrl = "https://www.${formattedName}.com"

        _isLoading.value = true
        viewModelScope.launch {
            try {
                val apiService = ApiClient.apiService
                val result = apiService.getData(fullUrl, 5)
                _response.value = result
            } catch (e: Exception) {
                _error.value = e.localizedMessage
            } finally {
                _isLoading.value = false
            }
        }
    }
}
