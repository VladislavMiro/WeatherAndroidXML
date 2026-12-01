package weatherListView.domain.interfaces

import weatherListView.domain.models.Region

interface ILocationListApiRepository {

    suspend fun fetchData(query: String): Result<List<Region>>

}