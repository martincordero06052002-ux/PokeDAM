package com.example.pokedam.data.local;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.PrimaryKey;

@Entity(tableName = "my_pokemons",
        foreignKeys = @ForeignKey(entity = User.class,
                parentColumns = "userId",
                childColumns = "ownerId",
                onDelete = ForeignKey.CASCADE))
public class MyPokemon {
    @PrimaryKey(autoGenerate = true)
    public int internalId;

    public int pokemonApiId;
    public String name;
    public int baseStat;
    public String imageUrl;
    public String type;

    public int ownerId;
}