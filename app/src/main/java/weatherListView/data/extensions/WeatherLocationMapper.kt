package weatherListView.data.extensions

import weatherListView.data.dto.CoordinatesEntity
import weatherListView.domain.models.CoordinatesDomain
import weatherListView.domain.models.LocationWeather

fun CoordinatesEntity.toDomain(): CoordinatesDomain {
    return CoordinatesDomain(
        id = this.id,
        lat = this.lat,
        lon = this.lon
    )
}

fun CoordinatesDomain.toEntity(): CoordinatesEntity {
    return CoordinatesEntity(
        id = this.id,
        lat = this.lat,
        lon = this.lon
    )
}

fun LocationWeather.toEntity(): CoordinatesEntity {
    return CoordinatesEntity(
        id = this.coordinates.id,
        lat = this.coordinates.lat,
        lon = this.coordinates.lon
    )
}

