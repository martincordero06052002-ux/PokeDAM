package com.example.pokedam.utils;

import android.content.Context;
import android.content.SharedPreferences;

public class SessionManager {
    // Nombre del archivo de preferencias
    private static final String PREF_NAME = "PokeSession";
    // Clave para guardar el ID
    private static final String KEY_USER_ID = "userId";

    private SharedPreferences prefs;

    public SessionManager(Context context) {
        // MODE_PRIVATE: Solo esta app puede acceder a estos datos
        prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    // Guardar la sesión cuando el usuario hace login
    public void saveUserId(int id) {
        prefs.edit().putInt(KEY_USER_ID, id).apply();
    }

    // Obtener el ID del usuario actual (devuelve -1 si no hay nadie logueado)
    public int getUserId() {
        return prefs.getInt(KEY_USER_ID, -1);
    }

    // Cerrar sesión (Borrar datos)
    public void logout() {
        prefs.edit().clear().apply();
    }
}