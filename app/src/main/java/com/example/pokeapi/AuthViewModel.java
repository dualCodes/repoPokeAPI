package com.example.pokeapi;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;

public class AuthViewModel extends AndroidViewModel {
    private final PokemonRepository repository;
    public MutableLiveData<User> loggedUser = new MutableLiveData<>();
    public MutableLiveData<String> errorMsg = new MutableLiveData<>();

    public AuthViewModel(@NonNull Application application) {
        super(application);
        repository = new PokemonRepository(application);
    }

    public void login(String username, String password) {
        User user = repository.login(username, password);
        if (user != null) {
            loggedUser.postValue(user);
        } else {
            errorMsg.postValue("Credenciales inválidas");
        }
    }

    public void register(String username, String password) {
        if (username.isEmpty() || password.isEmpty()) {
            errorMsg.postValue("Campos vacíos");
            return;
        }
        User newUser = new User(username, password);
        long id = repository.register(newUser);
        if (id != -1) {
            newUser.uid = (int) id;
            loggedUser.postValue(newUser);
        } else {
            errorMsg.postValue("Usuario ya existe");
        }
    }
}