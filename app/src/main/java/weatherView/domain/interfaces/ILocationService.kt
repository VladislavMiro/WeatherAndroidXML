package weatherView.domain.interfaces

import weatherView.data.models.Coordinates

interface ILocationService {
    suspend fun gerCurrentLocation(): Result<Coordinates>
}