package weatherListView.domain.interfaces

import weatherListView.domain.models.CoordinatesDomain

interface IDeleteCoordinatesUseCase {
    suspend fun delete(data: CoordinatesDomain): Result<Unit>
}