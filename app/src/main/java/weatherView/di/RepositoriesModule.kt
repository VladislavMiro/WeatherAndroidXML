package weatherView.di

import androidx.annotation.BinderThread
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import weatherView.data.repositories.LocationRepository
import weatherView.data.repositories.WeatherApiRepository
import weatherView.domain.interfaces.ILocationServiceRepository
import weatherView.domain.interfaces.IWeatherApiRepository
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoriesModule {

    @Binds
    @Singleton
    abstract fun bindWeatherApiRepository(impl: WeatherApiRepository): IWeatherApiRepository

    @Binds
    @Singleton
    abstract fun bindLocationServiceRepository(impl: LocationRepository): ILocationServiceRepository

}