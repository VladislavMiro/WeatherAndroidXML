package weatherListView.domain.interfaces

import kotlinx.coroutines.flow.Flow
import weatherListView.domain.models.CoordinatesDomain

interface IStorageManagerRepository {
    fun loadData(): Flow<List<CoordinatesDomain>>
    suspend fun insert(data: CoordinatesDomain)
    suspend fun delete(data: CoordinatesDomain)
}