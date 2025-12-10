package com.example.pokeapi;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.example.pokeapi.databinding.FragmentListBinding;

public class ListFragment extends Fragment {
    private FragmentListBinding binding;
    private PokemonViewModel viewModel;

    @Override
    public View onCreateView(LayoutInflater i, ViewGroup c, Bundle s) {
        binding = FragmentListBinding.inflate(i, c, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        viewModel = new ViewModelProvider(this).get(PokemonViewModel.class);
        PokemonAdapter adapter = new PokemonAdapter(pokemon -> {
            Bundle bundle = new Bundle();
            bundle.putInt("pokemonId", pokemon.remoteId);
            Navigation.findNavController(view).navigate(R.id.action_list_to_detail, bundle);
        });

        binding.recycler.setLayoutManager(new LinearLayoutManager(getContext()));
        binding.recycler.setAdapter(adapter);

        binding.fabSearch.setOnClickListener(v ->
                Navigation.findNavController(view).navigate(R.id.action_list_to_search)
        );

        viewModel.getUserPokemons(MainActivity.CURRENT_USER_ID).observe(getViewLifecycleOwner(), adapter::setList);

        viewModel.getTotalPower(MainActivity.CURRENT_USER_ID).observe(getViewLifecycleOwner(), power ->
                binding.tvTotalPower.setText("PODER TOTAL: " + power)
        );
    }
}