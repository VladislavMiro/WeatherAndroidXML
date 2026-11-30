package weatherListView.data.managers.interfaces

import androidx.room3.Dao
import androidx.room3.Delete
import androidx.room3.Insert
import androidx.room3.OnConflictStrategy
import androidx.room3.Query
import kotlinx.coroutines.flow.Flow
import weatherListView.data.dto.CoordinatesEntity

@Dao
interface ILocationStorageManager {

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(location: CoordinatesEntity)

    @Delete
    suspend fun delete(location: CoordinatesEntity)

    @Query("SELECT * FROM locations")
    fun loadData(): Flow<List<CoordinatesEntity>>

}