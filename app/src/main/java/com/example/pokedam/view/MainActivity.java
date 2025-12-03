package com.example.pokedam.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.pokedam.R;
import com.example.pokedam.utils.SessionManager;
import com.example.pokedam.view.adapter.PokemonAdapter;
import com.example.pokedam.viewmodel.MainViewModel;
//Facundo Martín Cordero
public class MainActivity extends AppCompatActivity {

    private MainViewModel viewModel;
    private PokemonAdapter adapter;
    private SessionManager session;
    private View emptyStateView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Toolbar toolbar = findViewById(R.id.topAppBar);
        setSupportActionBar(toolbar);

        // Inicialización de componentes
        session = new SessionManager(this);
        emptyStateView = findViewById(R.id.tvEmptyState);

        // Configurar RecyclerView
        RecyclerView rv = findViewById(R.id.recyclerView);
        rv.setLayoutManager(new LinearLayoutManager(this));

        adapter = new PokemonAdapter(pokemon -> {
            // Ir al detalle al pulsar un pokemon
            Intent i = new Intent(this, DetailActivity.class);
            i.putExtra("name", pokemon.name);
            i.putExtra("power", pokemon.baseStat);
            i.putExtra("type", pokemon.type);
            i.putExtra("image", pokemon.imageUrl);
            startActivity(i);
        });
        rv.setAdapter(adapter);

        // ViewModel y Observación de Datos
        viewModel = new ViewModelProvider(this).get(MainViewModel.class);
        viewModel.getPokemons(session.getUserId()).observe(this, list -> {
            adapter.setList(list);

            // Lógica de visualización (Lista vs Vacío)
            if (list.isEmpty()) {
                emptyStateView.setVisibility(View.VISIBLE);
                rv.setVisibility(View.GONE);
            } else {
                emptyStateView.setVisibility(View.GONE);
                rv.setVisibility(View.VISIBLE);
            }
        });

        // Acción del Botón Buscar
        findViewById(R.id.btnSearch).setOnClickListener(v -> {
            startActivity(new Intent(this, HuntActivity.class));
        });
    }

    // --- MENÚ SUPERIOR (Tres puntitos) ---

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == R.id.action_logout) {
            session.logout();

            // Volver al Login borrando el historial
            Intent intent = new Intent(this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}