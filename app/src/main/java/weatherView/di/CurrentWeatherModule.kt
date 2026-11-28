package weatherView.di

import android.content.Context
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import weatherView.data.LocationService
import weatherView.domain.interfaces.ILocationService
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class CurrentWeatherModule {

    @Binds
    @Singleton
    abstract fun locationService(locationService: LocationService): ILocationService

}