package weatherView.data.services

import android.Manifest
import android.content.Context
import androidx.annotation.RequiresPermission
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import com.google.android.gms.tasks.CancellationTokenSource
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.tasks.await
import weatherView.domain.interfaces.ILocationService
import weatherView.data.models.Coordinates
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class LocationService @Inject constructor(
    @ApplicationContext context: Context
) : ILocationService {

    private val location = LocationServices.getFusedLocationProviderClient(context.applicationContext)

    @RequiresPermission(allOf = [Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION])
    override suspend fun gerCurrentLocation(): Result<Coordinates>  {
        val cancellationTokenSource = CancellationTokenSource()

        try {
            val coord = location.getCurrentLocation(
                Priority.PRIORITY_HIGH_ACCURACY,
                cancellationTokenSource.token
            ).await()

            val coordinates = Coordinates(
                longitude = coord.longitude,
                latitude = coord.latitude
            )

            return Result.success(coordinates)


        } catch (error: Exception) {
            return Result.failure(error)
        }
    }

}