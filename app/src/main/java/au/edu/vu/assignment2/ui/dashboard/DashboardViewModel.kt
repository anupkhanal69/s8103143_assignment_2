package au.edu.vu.assignment2.ui.dashboard

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import au.edu.vu.assignment2.data.model.Entity
import au.edu.vu.assignment2.data.repository.Repository

class DashboardViewModel : ViewModel() {

    private val _entities = MutableLiveData<List<Entity>>(emptyList())
    val entities: LiveData<List<Entity>> = _entities

    fun load() {
        _entities.value = Repository.getEntities()
    }
}
