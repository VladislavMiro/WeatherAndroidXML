package weatherView.data.repositories

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import weatherView.data.models.Coordinates
import weatherView.domain.interfaces.ILocationService
import weatherView.domain.interfaces.ILocationServiceRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class LocationRepository @Inject constructor(
    private val locationService: ILocationService
) : ILocationServiceRepository {

    override suspend fun getLocation(): Result<Coordinates> {
        return withContext(Dispatchers.IO) {
            locationService.gerCurrentLocation()
        }
    }

}