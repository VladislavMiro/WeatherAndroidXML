package weatherListView.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import weatherListView.domain.interfaces.IFetchLocationsUseCase
import weatherListView.domain.interfaces.ILocationListApiRepository
import weatherListView.domain.useCases.FetchLocationsUseCase

@Module
@InstallIn(SingletonComponent::class)
class WeatherListModule {

    @Provides
    fun provideLocationUseCase(repository: ILocationListApiRepository): IFetchLocationsUseCase {
        return FetchLocationsUseCase(repository)
    }

}