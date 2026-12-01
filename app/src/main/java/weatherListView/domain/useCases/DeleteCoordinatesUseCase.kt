package weatherListView.domain.useCases

import weatherListView.domain.interfaces.IDeleteCoordinatesUseCase
import weatherListView.domain.interfaces.IStorageManagerRepository
import weatherListView.domain.models.CoordinatesDomain
import javax.inject.Inject

class DeleteCoordinatesUseCase @Inject constructor(
    private val repository: IStorageManagerRepository
) : IDeleteCoordinatesUseCase {

    override suspend fun delete(data: CoordinatesDomain): Result<Unit> {
        try {
            repository.delete(data)

            return Result.success(Unit)
        } catch (error: Exception ) {
            return Result.failure(error)
        }
    }
}