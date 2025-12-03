package com.example.pokedam.data.local;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.example.pokedam.data.local.MyPokemon;
import com.example.pokedam.data.local.User;

@Database(entities = {User.class, MyPokemon.class}, version = 1)
public abstract class AppDatabase extends RoomDatabase {
    public abstract AppDao appDao();

    private static volatile AppDatabase INSTANCE;
    public static AppDatabase getDatabase(final Context context) {
        if (INSTANCE == null) {
            synchronized (AppDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(context.getApplicationContext(),
                            AppDatabase.class, "poke_dam_db").allowMainThreadQueries().build();
                }
            }
        }
        return INSTANCE;
    }
}