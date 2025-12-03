package com.example.pokedam.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;

import com.example.pokedam.data.local.AppDao;
import com.example.pokedam.data.local.AppDatabase;
import com.example.pokedam.data.local.MyPokemon;
import com.example.pokedam.data.remote.PokeApiService;
import com.example.pokedam.data.remote.PokemonApiResponse;

import java.util.Random;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class HuntViewModel extends AndroidViewModel {
    private AppDao dao;
    private PokeApiService apiService;

    // LiveData para comunicar a la UI
    public MutableLiveData<PokemonApiResponse> wildPokemon = new MutableLiveData<>();
    public MutableLiveData<String> message = new MutableLiveData<>();
    public MutableLiveData<Boolean> canCapture = new MutableLiveData<>();

    private int currentUserId;

    public HuntViewModel(@NonNull Application application) {
        super(application);
        dao = AppDatabase.getDatabase(application).appDao();

        // Configurar Retrofit
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl("https://pokeapi.co/api/v2/")
                .addConverterFactory(GsonConverterFactory.create())
                .build();
        apiService = retrofit.create(PokeApiService.class);
    }

    public void setCurrentUserId(int id) { this.currentUserId = id; }

    public void searchRandomPokemon() {
        int randomId = new Random().nextInt(898) + 1;
        apiService.getPokemonInfo(randomId).enqueue(new Callback<PokemonApiResponse>() {
            @Override
            public void onResponse(Call<PokemonApiResponse> call, Response<PokemonApiResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    wildPokemon.postValue(response.body());
                    checkCaptureRules(response.body());
                }
            }
            @Override
            public void onFailure(Call<PokemonApiResponse> call, Throwable t) {
                message.postValue("Error de conexión");
            }
        });
    }

    private void checkCaptureRules(PokemonApiResponse wild) {
        int userPokemonCount = dao.getUserPokemonCount(currentUserId);

        int duplicates = dao.countSpecificPokemon(currentUserId, wild.id);
        if (duplicates > 0) {
            message.postValue("¡Ya tienes este Pokémon!");
            canCapture.postValue(false);
            return;
        }

        if (userPokemonCount == 0) {
            message.postValue("¡Tu primer Pokémon! Puedes capturarlo.");
            canCapture.postValue(true);
            return;
        }

        int wildPower = wild.stats.get(0).base_stat;
        int myTotalPower = dao.getUserTotalPower(currentUserId);

        if (myTotalPower > wildPower) {
            message.postValue("¡Eres fuerte! Puedes capturarlo.");
            canCapture.postValue(true);
        } else {
            message.postValue("Es demasiado fuerte (" + wildPower + " vs tu " + myTotalPower + ")");
            canCapture.postValue(false);
        }
    }

    public void capturePokemon() {
        PokemonApiResponse p = wildPokemon.getValue();
        if (p != null) {
            MyPokemon newP = new MyPokemon();
            newP.ownerId = currentUserId;
            newP.pokemonApiId = p.id;
            newP.name = p.name;
            newP.baseStat = p.stats.get(0).base_stat;
            newP.imageUrl = p.sprites.front_default;
            newP.type = p.types.get(0).type.name;

            dao.insertPokemon(newP);
            message.postValue("¡Capturado con éxito!");
        }
    }
}