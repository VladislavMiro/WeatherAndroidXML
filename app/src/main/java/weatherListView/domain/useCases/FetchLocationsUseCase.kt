package weatherListView.domain.useCases

import weatherListView.domain.models.Region
import weatherListView.domain.interfaces.IFetchLocationsUseCase
import weatherListView.domain.interfaces.ILocationListApiRepository
import javax.inject.Inject

class FetchLocationsUseCase @Inject constructor(
    private val fetchLocationsRepository: ILocationListApiRepository
) : IFetchLocationsUseCase {

    override suspend fun fetchLocation(query: String): Result<List<Region>> {
        return fetchLocationsRepository.fetchData(query)
    }

}