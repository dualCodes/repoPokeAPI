package com.example.pokeapi;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.pokeapi.databinding.ItemPokemonBinding;
import java.util.ArrayList;
import java.util.List;

public class PokemonAdapter extends RecyclerView.Adapter<PokemonAdapter.ViewHolder> {
    private List<PokemonEntity> list = new ArrayList<>();
    private final OnItemClick listener;

    public interface OnItemClick {
        void onClick(PokemonEntity pokemon);
    }

    public PokemonAdapter(OnItemClick listener) {
        this.listener = listener;
    }

    public void setList(List<PokemonEntity> list) {
        this.list = list;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new ViewHolder(ItemPokemonBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        PokemonEntity p = list.get(position);
        holder.binding.tvName.setText(p.name);
        holder.binding.tvPower.setText("Poder: " + p.baseStat);
        holder.itemView.setOnClickListener(v -> listener.onClick(p));
    }

    @Override
    public int getItemCount() { return list.size(); }

    static class ViewHolder extends RecyclerView.ViewHolder {
        ItemPokemonBinding binding;
        public ViewHolder(ItemPokemonBinding b) { super(b.getRoot()); binding = b; }
    }
}