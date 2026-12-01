package weatherListView.domain.useCases

import weatherListView.domain.Region
import weatherListView.domain.interfaces.IInsertCoordinatesUseCase
import weatherListView.domain.interfaces.IStorageManagerRepository
import weatherListView.domain.models.CoordinatesDomain
import javax.inject.Inject

class InsertCoordinatesUseCase @Inject constructor(
    private val repository: IStorageManagerRepository
) : IInsertCoordinatesUseCase {

    override suspend fun insert(data: CoordinatesDomain): Result<Unit> {
        try {
            repository.insert(data)

            return Result.success(Unit)
        } catch (error: Exception) {
            return Result.failure(error)
        }
    }

}