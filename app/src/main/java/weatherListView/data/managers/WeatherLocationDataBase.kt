package weatherListView.data.managers

import androidx.room3.Database
import androidx.room3.RoomDatabase
import weatherListView.data.managers.interfaces.ILocationStorageManager
import weatherListView.data.dto.CoordinatesEntity

@Database(entities = [CoordinatesEntity::class], version = 1)
abstract class WeatherLocationDataBase : RoomDatabase() {
    abstract fun storageManager(): ILocationStorageManager
}