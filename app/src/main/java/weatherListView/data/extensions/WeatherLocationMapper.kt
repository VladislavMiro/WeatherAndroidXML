package weatherListView.data.extensions

import weatherListView.data.dto.CoordinatesEntity
import weatherListView.domain.models.CoordinatesDomain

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

