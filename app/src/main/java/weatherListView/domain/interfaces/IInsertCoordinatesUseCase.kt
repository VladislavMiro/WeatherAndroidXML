package weatherListView.domain.interfaces

import weatherListView.domain.Region
import weatherListView.domain.models.CoordinatesDomain

interface IInsertCoordinatesUseCase {
    suspend fun insert(data: Region): Result<Unit>
}