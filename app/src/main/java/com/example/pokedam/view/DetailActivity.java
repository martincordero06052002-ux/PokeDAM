package com.example.pokedam.view;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.bumptech.glide.Glide;
import com.example.pokedam.R;

public class DetailActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Volver");
        }

        ImageView iv = findViewById(R.id.ivDetailImage);
        TextView tvName = findViewById(R.id.tvDetailName);
        TextView tvPower = findViewById(R.id.tvDetailPower);
        TextView tvType = findViewById(R.id.tvDetailType);

        // Recibimos los datos pasados desde el Adapter
        if (getIntent() != null) {
            String name = getIntent().getStringExtra("name");
            int power = getIntent().getIntExtra("power", 0);
            String type = getIntent().getStringExtra("type");
            String url = getIntent().getStringExtra("image");

            tvName.setText(name.toUpperCase());
            tvPower.setText("Poder Base: " + power);
            tvType.setText("Tipo: " + type);
            Glide.with(this).load(url).into(iv);
        }
    }
    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}