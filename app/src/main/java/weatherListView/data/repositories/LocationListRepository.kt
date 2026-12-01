package weatherListView.data.repositories

import Core.data.ILocationApiService
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import weatherListView.data.extensions.toDomain
import weatherListView.domain.models.Region
import weatherListView.domain.interfaces.ILocationListApiRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class LocationListApiRepository @Inject constructor(
    private val locationNetworkService: ILocationApiService
) : ILocationListApiRepository {

    override suspend fun fetchData(query: String): Result<List<Region>> {
        return withContext(Dispatchers.IO) {
            try {
                val data = locationNetworkService.fetchLocation(query)
                val mappedData = data.map { it.toDomain() }

                Result.success(mappedData)
            } catch (error: Exception) {
                Result.failure(error)
            }
        }
    }

}