package com.example.pokeapi;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import java.util.List;

@Dao
public interface PokemonDao {
    @Insert
    void insert(PokemonEntity pokemon);

    @Query("SELECT * FROM pokemons WHERE userId = :userId")
    LiveData<List<PokemonEntity>> getUserPokemons(int userId);

    @Query("SELECT COALESCE(SUM(baseStat), 0) FROM pokemons WHERE userId = :userId")
    LiveData<Integer> getUserTotalPower(int userId);

    @Query("SELECT COALESCE(SUM(baseStat), 0) FROM pokemons WHERE userId = :userId")
    int getUserTotalPowerSync(int userId);

    @Query("SELECT COUNT(*) FROM pokemons WHERE userId = :userId")
    int getUserPokemonCount(int userId);

    @Query("SELECT COUNT(*) FROM pokemons WHERE userId = :userId AND remoteId = :remoteId")
    int countPokemonById(int userId, int remoteId);
}