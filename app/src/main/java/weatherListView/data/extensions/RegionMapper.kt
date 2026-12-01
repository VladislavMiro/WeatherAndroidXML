package weatherListView.data.extensions

import Core.data.dto.RegionDTO
import weatherListView.domain.models.Region

fun RegionDTO.toDomain(): Region {
    return Region(
        name = this.name,
        country = this.country,
        lat = this.lat,
        lon = this.lon
    )
}
