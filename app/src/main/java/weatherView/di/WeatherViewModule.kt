package weatherView.di

import android.content.Context
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import weatherView.data.services.LocationService
import weatherView.domain.interfaces.ILocationService
import weatherView.domain.interfaces.ILocationServiceRepository
import weatherView.domain.interfaces.IWeatherApiRepository
import weatherView.domain.interfaces.IWeatherApiUseCase
import weatherView.domain.useCases.WeatherApiUseCase
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object WeatherViewModule {

    @Provides
    @Singleton
    fun locationService(@ApplicationContext context: Context): ILocationService {
        return LocationService(context)
    }

    @Provides
    fun weatherApiUseCase(weatherApiRepository: IWeatherApiRepository,
                          locationServiceRepository: ILocationServiceRepository
    ): IWeatherApiUseCase {
        return WeatherApiUseCase(weatherApiRepository, locationServiceRepository)
    }

}