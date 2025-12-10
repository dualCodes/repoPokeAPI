package com.example.pokeapi;

import android.app.Application;
import androidx.lifecycle.LiveData;
import retrofit2.Call;
import java.util.List;

public class PokemonRepository {
    private final UserDao userDao;
    private final PokemonDao pokemonDao;

    public PokemonRepository(Application application) {
        AppDatabase db = AppDatabase.getDatabase(application);
        userDao = db.userDao();
        pokemonDao = db.pokemonDao();
    }

    public User login(String username, String password) {
        return userDao.login(username, password);
    }

    public long register(User user) {
        if (userDao.checkUserExists(user.username) != null) return -1;
        return userDao.insert(user);
    }

    public LiveData<List<PokemonEntity>> getUserPokemons(int userId) {
        return pokemonDao.getUserPokemons(userId);
    }

    public LiveData<Integer> getUserTotalPower(int userId) {
        return pokemonDao.getUserTotalPower(userId);
    }

    public Call<PokemonDetailResponse> getPokemonFromApi(int id) {
        return RetrofitClient.getService().getPokemon(id);
    }

    public boolean canCatch(int userId, int wildPower) {
        int count = pokemonDao.getUserPokemonCount(userId);
        if (count == 0) return true;
        int totalPower = pokemonDao.getUserTotalPowerSync(userId);
        return totalPower > wildPower;
    }

    public boolean hasPokemon(int userId, int remoteId) {
        return pokemonDao.countPokemonById(userId, remoteId) > 0;
    }

    public void catchPokemon(PokemonEntity pokemon) {
        pokemonDao.insert(pokemon);
    }
}