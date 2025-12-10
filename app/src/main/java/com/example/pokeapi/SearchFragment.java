package com.example.pokeapi;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;
import com.bumptech.glide.Glide;
import com.example.pokeapi.databinding.FragmentSearchBinding;

public class SearchFragment extends Fragment {
    private FragmentSearchBinding binding;
    private PokemonViewModel viewModel;
    private PokemonDetailResponse currentPokemon;

    @Override
    public View onCreateView(LayoutInflater i, ViewGroup c, Bundle s) {
        binding = FragmentSearchBinding.inflate(i, c, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        viewModel = new ViewModelProvider(this).get(PokemonViewModel.class);
        viewModel.searchRandomPokemon();

        viewModel.searchResult.observe(getViewLifecycleOwner(), p -> {
            currentPokemon = p;
            binding.tvWildName.setText(p.name);
            binding.tvWildPower.setText("Poder: " + (p.stats.isEmpty() ? 0 : p.stats.get(0).base_stat));
            Glide.with(this).load(p.sprites.front_default).into(binding.imgWild);
            binding.btnCapture.setEnabled(true);
        });

        binding.btnCapture.setOnClickListener(v -> {
            if (currentPokemon != null)
                viewModel.tryCapture(MainActivity.CURRENT_USER_ID, currentPokemon);
        });

        viewModel.captureStatus.observe(getViewLifecycleOwner(), status -> {
            if ("SUCCESS".equals(status)) {
                Toast.makeText(getContext(), "¡Capturado!", Toast.LENGTH_SHORT).show();
                Navigation.findNavController(view).popBackStack();
            } else {
                Toast.makeText(getContext(), status, Toast.LENGTH_SHORT).show();
            }
        });
    }
}