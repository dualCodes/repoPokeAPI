package com.example.pokeapi;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

@Entity(tableName = "pokemons",
        foreignKeys = @ForeignKey(entity = User.class,
                parentColumns = "uid",
                childColumns = "userId",
                onDelete = ForeignKey.CASCADE),
        indices = {@Index("userId")})
public class PokemonEntity {
    @PrimaryKey(autoGenerate = true)
    public int id;
    public int remoteId;
    public String name;
    public int baseStat;
    public String type;
    public String imageUrl;
    public int userId;

    public PokemonEntity(int remoteId, String name, int baseStat, String type, String imageUrl, int userId) {
        this.remoteId = remoteId;
        this.name = name;
        this.baseStat = baseStat;
        this.type = type;
        this.imageUrl = imageUrl;
        this.userId = userId;
    }
}