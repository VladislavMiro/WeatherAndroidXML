package weatherListView.data.repositories

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import weatherListView.data.extensions.toDomain
import weatherListView.data.extensions.toEntity
import weatherListView.data.managers.interfaces.ILocationStorageManager
import weatherListView.domain.interfaces.IStorageManagerRepository
import weatherListView.domain.models.CoordinatesDomain
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class StorageManagerRepository @Inject constructor(
    private var storageManager: ILocationStorageManager
) : IStorageManagerRepository {

    override fun loadData(): Flow<List<CoordinatesDomain>> {
        return storageManager.loadData().map() { entities ->
            entities.map { it.toDomain() }
        }
    }

    override suspend fun insert(data: CoordinatesDomain) {
        val data = data.toEntity()

        storageManager.insert(data)
    }

    override suspend fun delete(data: CoordinatesDomain) {
        val data = data.toEntity()

        storageManager.delete(data)
    }


}