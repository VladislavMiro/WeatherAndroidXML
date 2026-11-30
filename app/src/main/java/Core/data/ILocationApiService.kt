package Core.data

import Core.data.dto.RegionDTO
import retrofit2.http.GET
import retrofit2.http.Query

interface ILocationApiService {

    @GET("search.json?")
    suspend fun fetchLocation(
        @Query("q") query: String
    ): List<RegionDTO>

}