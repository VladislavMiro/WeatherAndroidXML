package weatherListView.domain.interfaces

import weatherListView.domain.Region

interface ILocationListApiRepository {

    suspend fun fetchData(query: String): Result<List<Region>>

}