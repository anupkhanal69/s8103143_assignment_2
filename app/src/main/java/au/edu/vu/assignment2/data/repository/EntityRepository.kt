package au.edu.vu.assignment2.data.repository

import au.edu.vu.assignment2.data.model.Entity

// Simple wrapper over local repository so anything referencing this compiles.
class EntityRepository {
    suspend fun fetch(): List<Entity> = Repository.getEntities()
}
