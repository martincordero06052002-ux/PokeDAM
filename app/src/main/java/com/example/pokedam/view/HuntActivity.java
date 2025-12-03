package com.example.pokedam.view;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import com.bumptech.glide.Glide;
import com.example.pokedam.R;
import com.example.pokedam.utils.SessionManager;
import com.example.pokedam.viewmodel.HuntViewModel;

public class HuntActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hunt);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Volver");
        }

        HuntViewModel viewModel = new ViewModelProvider(this).get(HuntViewModel.class);
        SessionManager session = new SessionManager(this);
        viewModel.setCurrentUserId(session.getUserId());

        ImageView iv = findViewById(R.id.ivWildPokemon);
        TextView tvName = findViewById(R.id.tvWildName);
        TextView tvPower = findViewById(R.id.tvWildPower);
        Button btnCapture = findViewById(R.id.btnCapture);

        // Iniciar búsqueda
        viewModel.searchRandomPokemon();

        viewModel.wildPokemon.observe(this, pokemon -> {
            tvName.setText(pokemon.name.toUpperCase());
            if(!pokemon.stats.isEmpty()) {
                tvPower.setText("Poder: " + pokemon.stats.get(0).base_stat);
            }
            Glide.with(this).load(pokemon.sprites.front_default).into(iv);
        });

        viewModel.message.observe(this, msg ->
                Toast.makeText(this, msg, Toast.LENGTH_LONG).show()
        );

        viewModel.canCapture.observe(this, can -> {
            btnCapture.setEnabled(can);
            btnCapture.setText(can ? "¡CAPTURAR!" : "IMPOSIBLE CAPTURAR");
        });

        btnCapture.setOnClickListener(v -> {
            viewModel.capturePokemon();
            finish(); // Volver al listado
        });
    }
    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}