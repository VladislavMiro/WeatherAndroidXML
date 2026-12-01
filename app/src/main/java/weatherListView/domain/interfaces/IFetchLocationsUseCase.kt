package weatherListView.domain.interfaces

import weatherListView.domain.models.Region

interface IFetchLocationsUseCase {

    suspend fun fetchLocation(query: String): Result<List<Region>>
    
}