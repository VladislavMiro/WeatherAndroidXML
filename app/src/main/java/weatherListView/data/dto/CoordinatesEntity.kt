package weatherListView.data.dto

import androidx.room3.ColumnInfo
import androidx.room3.Entity
import androidx.room3.Index
import androidx.room3.PrimaryKey

@Entity(
    tableName = "locations",)
    //indices = [Index(value = ["latitude", "longitude"], unique = true)])
data class CoordinatesEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,

    @ColumnInfo(name = "latitude")
    val lat: Float,

    @ColumnInfo(name = "longitude")
    val lon: Float
)
