package com.example.pokeapi;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.bumptech.glide.Glide;
import com.example.pokeapi.databinding.FragmentDetailBinding;

public class DetailFragment extends Fragment {
    private FragmentDetailBinding binding;

    @Override
    public View onCreateView(LayoutInflater i, ViewGroup c, Bundle s) {
        binding = FragmentDetailBinding.inflate(i, c, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        int pokemonId = 0;
        if (getArguments() != null) {
            pokemonId = getArguments().getInt("pokemonId");
        }

        PokemonViewModel viewModel = new ViewModelProvider(this).get(PokemonViewModel.class);

        viewModel.loadPokemonDetail(pokemonId);
        viewModel.searchResult.observe(getViewLifecycleOwner(), p -> {
            binding.tvDetailName.setText(p.name);
            binding.tvDetailPower.setText("Poder: " + (p.stats.isEmpty() ? 0 : p.stats.get(0).base_stat));
            String type = p.types.isEmpty() ? "Normal" : p.types.get(0).type.name;
            binding.tvDetailType.setText("Tipo: " + type);
            Glide.with(this).load(p.sprites.front_default).into(binding.imgDetail);
        });
    }
}