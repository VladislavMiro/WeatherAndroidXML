package weatherListView.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import weatherListView.data.repositories.LocationListApiRepository
import weatherListView.data.repositories.LocationWeatherAPIRepository
import weatherListView.data.repositories.StorageManagerRepository
import weatherListView.domain.interfaces.ILocationListApiRepository
import weatherListView.domain.interfaces.ILocationWeatherAPIRepository
import weatherListView.domain.interfaces.IStorageManagerRepository
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
abstract class WeatherListRepositoriesModule {

    @Binds
    @Singleton
    abstract fun bindLocationListRepository(impl: LocationListApiRepository): ILocationListApiRepository

    @Binds
    @Singleton
    abstract fun bindStorageManagerRepository(impl: StorageManagerRepository): IStorageManagerRepository

    @Binds
    @Singleton
    abstract fun bindLocationWeatherAPIRepository(impl: LocationWeatherAPIRepository): ILocationWeatherAPIRepository

}