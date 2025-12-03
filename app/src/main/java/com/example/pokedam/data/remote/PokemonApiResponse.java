package com.example.pokedam.data.remote;

import java.util.List;

// Clase principal de respuesta
public class PokemonApiResponse {
    public int id;
    public String name;
    public Sprites sprites;
    public List<Stat> stats;
    public List<TypeSlot> types;

    public class Sprites {
        public String front_default;
    }
    public class Stat {
        public int base_stat;
        public StatInfo stat;
    }
    public class StatInfo {
        public String name; // buscamos "hp" o "attack" como poder? El PDF dice "base_stat" genérico, usaremos el primero o suma.
    }
    public class TypeSlot {
        public TypeInfo type;
    }
    public class TypeInfo {
        public String name;
    }
}