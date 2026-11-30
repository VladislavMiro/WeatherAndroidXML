package weatherListView.domain.interfaces

import weatherListView.domain.Region

interface IFetchLocationsUseCase {

    suspend fun fetchLocation(query: String): Result<List<Region>>
    
}