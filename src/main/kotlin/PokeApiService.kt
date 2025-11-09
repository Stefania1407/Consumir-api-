import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query


interface PokeApiService {

    @GET("pokemon")
    fun getPokemonList(
        @Query("limit") limit: Int = 10
    ): Call<PokemonResponse>

    // 2. Obtener detalle de un Pokémon específico
    @GET("pokemon/{name}")
    fun getPokemonDetail(
        @Path("name") name: String
    ): Call<PokemonDetail>


    // 3. Obtener tipos de Pokémon
    @GET("type")
    fun getPokemonTypes(): Call<TypeResponse>
}


