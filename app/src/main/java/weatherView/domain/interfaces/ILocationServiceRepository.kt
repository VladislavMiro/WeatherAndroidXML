package weatherView.domain.interfaces

import weatherView.data.models.Coordinates

interface ILocationServiceRepository {
    suspend fun getLocation(): Result<Coordinates>
}