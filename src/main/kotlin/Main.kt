import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

fun main() {
    val api = RetrofitClient.instance

    // 1. Lista de Pokémon
    api.getPokemonList(5).enqueue(object : Callback<PokemonResponse> {
        override fun onResponse(call: Call<PokemonResponse>, response: Response<PokemonResponse>) {
            println("=== Lista de Pokémon ===")
            response.body()?.results?.forEach {
                println(it.name)
            }
        }

        override fun onFailure(call: Call<PokemonResponse>, t: Throwable) {
            println("Error al obtener lista: ${t.message}")
        }
    })

    // 2. Detalle de un Pokémon
    api.getPokemonDetail("pikachu").enqueue(object : Callback<PokemonDetail> {
        override fun onResponse(call: Call<PokemonDetail>, response: Response<PokemonDetail>) {
            val detail = response.body()
            println("\n=== Detalle de Pikachu ===")
            println("ID: ${detail?.id}, Altura: ${detail?.height}, Peso: ${detail?.weight}")
        }

        override fun onFailure(call: Call<PokemonDetail>, t: Throwable) {
            println("Error al obtener detalle: ${t.message}")
        }
    })

    // 3. Tipos de Pokémon
    api.getPokemonTypes().enqueue(object : Callback<TypeResponse> {
        override fun onResponse(call: Call<TypeResponse>, response: Response<TypeResponse>) {
            println("\n=== Tipos de Pokémon ===")
            response.body()?.results?.take(5)?.forEach {
                println(it.name)
            }
        }

        override fun onFailure(call: Call<TypeResponse>, t: Throwable) {
            println("Error al obtener tipos: ${t.message}")
        }
    })

    Thread.sleep(4000) // Espera para que se impriman las respuestas
}
