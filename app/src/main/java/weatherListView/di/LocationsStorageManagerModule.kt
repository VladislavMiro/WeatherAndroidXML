package weatherListView.di

import android.content.Context
import androidx.room3.Room
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import weatherListView.data.managers.WeatherLocationDataBase
import weatherListView.data.managers.interfaces.ILocationStorageManager
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object LocationsStorageManagerModule {

    @Provides
    @Singleton
    fun providesDataBase(@ApplicationContext context: Context): WeatherLocationDataBase {
        return Room.databaseBuilder(
            context,
            WeatherLocationDataBase::class.java,
            "weather_locations_data_base"
        ).build()
    }

    @Provides
    fun providesStorageManager(dataBase: WeatherLocationDataBase): ILocationStorageManager {
        return dataBase.storageManager()
    }

}