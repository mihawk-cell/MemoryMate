package au.edu.jcu.memorymate.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import au.edu.jcu.memorymate.data.MemoryRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ActivityViewModel @Inject constructor(
    private val repository: MemoryRepository
) : ViewModel() {

    fun saveScore(score: Int) {
        viewModelScope.launch {
            repository.saveGameResult(score)
        }
    }
}