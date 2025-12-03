package com.example.pokedam.data.local;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface AppDao {
    // Gestión de Usuarios
    @Insert
    long insertUser(User user);

    @Query("SELECT * FROM users WHERE username = :user AND password = :pass LIMIT 1")
    User login(String user, String pass);

    @Query("SELECT * FROM users WHERE username = :username LIMIT 1")
    User checkUserExists(String username);

    // Gestión de Pokemons
    @Insert
    void insertPokemon(MyPokemon pokemon);

    @Query("SELECT * FROM my_pokemons WHERE ownerId = :userId")
    LiveData<List<MyPokemon>> getUserPokemons(int userId);

    @Query("SELECT SUM(baseStat) FROM my_pokemons WHERE ownerId = :userId")
    int getUserTotalPower(int userId);

    @Query("SELECT COUNT(*) FROM my_pokemons WHERE ownerId = :userId AND pokemonApiId = :apiId")
    int countSpecificPokemon(int userId, int apiId);

    @Query("SELECT COUNT(*) FROM my_pokemons WHERE ownerId = :userId")
    int getUserPokemonCount(int userId);
}