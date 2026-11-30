package weatherListView.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import weatherListView.data.LocationListApiRepository
import weatherListView.domain.interfaces.ILocationListApiRepository
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
abstract class WeatherListRepositoriesModule {

    @Binds
    @Singleton
    abstract fun bindLocationListRepository(impl: LocationListApiRepository): ILocationListApiRepository

}