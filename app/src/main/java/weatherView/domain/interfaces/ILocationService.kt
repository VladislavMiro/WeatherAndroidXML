package weatherView.domain.interfaces

import weatherView.domain.models.Coordinates

interface ILocationService {
    suspend fun gerCurrentLocation(): Result<Coordinates>
}