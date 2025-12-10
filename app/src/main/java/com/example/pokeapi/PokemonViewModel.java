package com.example.pokeapi;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import java.util.List;
import java.util.Random;

public class PokemonViewModel extends AndroidViewModel {
    private final PokemonRepository repository;
    public MutableLiveData<PokemonDetailResponse> searchResult = new MutableLiveData<>();
    public MutableLiveData<String> captureStatus = new MutableLiveData<>();

    public PokemonViewModel(@NonNull Application application) {
        super(application);
        repository = new PokemonRepository(application);
    }

    public LiveData<List<PokemonEntity>> getUserPokemons(int userId) {
        return repository.getUserPokemons(userId);
    }

    public void searchRandomPokemon() {
        int randomId = new Random().nextInt(150) + 1;
        repository.getPokemonFromApi(randomId).enqueue(new Callback<PokemonDetailResponse>() {
            @Override
            public void onResponse(Call<PokemonDetailResponse> call, Response<PokemonDetailResponse> response) {
                if (response.isSuccessful()) searchResult.postValue(response.body());
            }

            @Override
            public void onFailure(Call<PokemonDetailResponse> call, Throwable t) {
                captureStatus.postValue("Error de conexión");
            }
        });
    }

    public void loadPokemonDetail(int id) {
        repository.getPokemonFromApi(id).enqueue(new Callback<PokemonDetailResponse>() {
            @Override
            public void onResponse(Call<PokemonDetailResponse> call, Response<PokemonDetailResponse> response) {
                if (response.isSuccessful()) searchResult.postValue(response.body());
            }
            @Override
            public void onFailure(Call<PokemonDetailResponse> call, Throwable t) {}
        });
    }

    public void tryCapture(int userId, PokemonDetailResponse pokemon) {
        new Thread(() -> {
            if (repository.hasPokemon(userId, pokemon.id)) {
                captureStatus.postValue("¡Ya tienes este Pokémon!");
                return;
            }

            int power = 0;
            if (pokemon.stats != null && !pokemon.stats.isEmpty()) {
                power = pokemon.stats.get(0).base_stat;
            }

            if (repository.canCatch(userId, power)) {
                repository.catchPokemon(new PokemonEntity(pokemon.id, pokemon.name, power, userId));
                captureStatus.postValue("SUCCESS");
            } else {
                captureStatus.postValue("No tienes suficiente poder");
            }
        }).start();
    }
}