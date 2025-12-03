package com.example.pokedam.view.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.pokedam.R;
import com.example.pokedam.data.local.MyPokemon;
import java.util.ArrayList;
import java.util.List;

public class PokemonAdapter extends RecyclerView.Adapter<PokemonAdapter.ViewHolder> {

    private List<MyPokemon> list = new ArrayList<>();
    private final OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(MyPokemon pokemon);
    }

    public PokemonAdapter(OnItemClickListener listener) {
        this.listener = listener;
    }

    public void setList(List<MyPokemon> newList) {
        this.list = newList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_pokemon, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        MyPokemon p = list.get(position);
        holder.tvName.setText(p.name.toUpperCase());
        holder.tvPower.setText("Poder: " + p.baseStat);

        holder.itemView.setOnClickListener(v -> listener.onItemClick(p));
    }

    @Override
    public int getItemCount() { return list.size(); }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvPower;
        public ViewHolder(View v) {
            super(v);
            tvName = v.findViewById(R.id.tvItemName);
            tvPower = v.findViewById(R.id.tvItemPower);
        }
    }
}