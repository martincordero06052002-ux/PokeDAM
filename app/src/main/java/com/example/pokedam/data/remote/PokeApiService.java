package com.example.pokedam.data.remote;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;

public interface PokeApiService {
    @GET("pokemon/{id}")
    Call<PokemonApiResponse> getPokemonInfo(@Path("id") int id);
}