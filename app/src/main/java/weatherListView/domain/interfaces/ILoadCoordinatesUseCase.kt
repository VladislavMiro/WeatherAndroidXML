package weatherListView.domain.interfaces

import kotlinx.coroutines.flow.Flow
import weatherListView.domain.models.CoordinatesDomain

interface ILoadCoordinatesUseCase {
    fun loadLocations(): Flow<List<CoordinatesDomain>>
}