package weatherListView.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import weatherListView.domain.interfaces.IDeleteCoordinatesUseCase
import weatherListView.domain.interfaces.IFetchLocationWeatherUseCase
import weatherListView.domain.interfaces.IFetchLocationsUseCase
import weatherListView.domain.interfaces.IInsertCoordinatesUseCase
import weatherListView.domain.interfaces.ILoadCoordinatesUseCase
import weatherListView.domain.interfaces.ILocationListApiRepository
import weatherListView.domain.interfaces.ILocationWeatherAPIRepository
import weatherListView.domain.interfaces.IStorageManagerRepository
import weatherListView.domain.useCases.DeleteCoordinatesUseCase
import weatherListView.domain.useCases.FetchLocationWeatherUseCase
import weatherListView.domain.useCases.FetchLocationsUseCase
import weatherListView.domain.useCases.InsertCoordinatesUseCase
import weatherListView.domain.useCases.LoadCoordinatesUseCase

@Module
@InstallIn(SingletonComponent::class)
object WeatherListModule {

    @Provides
    fun provideLocationUseCase(repository: ILocationListApiRepository): IFetchLocationsUseCase {
        return FetchLocationsUseCase(repository)
    }

    @Provides
    fun provideInsertCoordinatesUseCase(repository: IStorageManagerRepository): IInsertCoordinatesUseCase {
        return InsertCoordinatesUseCase(repository)
    }

    @Provides
    fun provideLoadCoordinatesUseCase(repository: IStorageManagerRepository): ILoadCoordinatesUseCase {
        return LoadCoordinatesUseCase(repository)
    }

    @Provides
    fun provideDeleteCoordinatesUseCase(repository: IStorageManagerRepository): IDeleteCoordinatesUseCase {
        return DeleteCoordinatesUseCase(repository)
    }

    @Provides
    fun provideFetchLocationWeatherUseCase(repository: ILocationWeatherAPIRepository): IFetchLocationWeatherUseCase {
        return FetchLocationWeatherUseCase(repository)
    }

}