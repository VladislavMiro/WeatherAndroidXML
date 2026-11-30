package weatherListView.domain.useCases

import kotlinx.coroutines.flow.Flow
import weatherListView.domain.interfaces.ILoadCoordinatesUseCase
import weatherListView.domain.interfaces.IStorageManagerRepository
import weatherListView.domain.models.CoordinatesDomain
import javax.inject.Inject

class LoadCoordinatesUseCase @Inject constructor(
    private val repository: IStorageManagerRepository
) : ILoadCoordinatesUseCase {

    override fun loadLocations(): Flow<List<CoordinatesDomain>> = repository.loadData()

}