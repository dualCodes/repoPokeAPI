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
import com.example.pokeapi.databinding.FragmentRegisterBinding;

public class RegisterFragment extends Fragment {
    private FragmentRegisterBinding binding;
    private AuthViewModel viewModel;

    @Override
    public View onCreateView(LayoutInflater i, ViewGroup c, Bundle s) {
        binding = FragmentRegisterBinding.inflate(i, c, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        viewModel = new ViewModelProvider(this).get(AuthViewModel.class);

        binding.btnRegister.setOnClickListener(v ->
                viewModel.register(binding.etRegUser.getText().toString(), binding.etRegPass.getText().toString())
        );

        viewModel.loggedUser.observe(getViewLifecycleOwner(), user -> {
            MainActivity.CURRENT_USER_ID = user.uid;
            Navigation.findNavController(requireView()).navigate(R.id.action_register_to_list);
        });

        viewModel.errorMsg.observe(getViewLifecycleOwner(), msg ->
                Toast.makeText(getContext(), msg, Toast.LENGTH_SHORT).show()
        );
    }
}