package weatherListView.domain.interfaces

import weatherListView.domain.models.CoordinatesDomain

interface IInsertCoordinatesUseCase {
    suspend fun insert(data: CoordinatesDomain): Result<Unit>
}