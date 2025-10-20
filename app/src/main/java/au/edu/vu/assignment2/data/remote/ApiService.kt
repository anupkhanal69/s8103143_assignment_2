package au.edu.vu.assignment2.data.remote

import au.edu.vu.assignment2.data.model.Entity

// Stub interface so the module compiles even if you don't use networking.
interface ApiService {
    suspend fun fetchEntities(): List<Entity>
}
