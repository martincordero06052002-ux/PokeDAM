package com.example.pokedam.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import com.example.pokedam.data.local.AppDao;
import com.example.pokedam.data.local.AppDatabase;
import com.example.pokedam.data.local.MyPokemon;
import java.util.List;

public class MainViewModel extends AndroidViewModel {

    private final AppDao dao;

    public MainViewModel(@NonNull Application application) {
        super(application);
        AppDatabase db = AppDatabase.getDatabase(application);
        dao = db.appDao();
    }

    /**
     * Obtiene la lista de pokemons de un usuario específico.
     * Devuelve LiveData: Si la base de datos cambia (ej: capturas uno nuevo),
     * la pantalla se actualizará sola automáticamente.
     */
    public LiveData<List<MyPokemon>> getPokemons(int userId) {
        return dao.getUserPokemons(userId);
    }
}