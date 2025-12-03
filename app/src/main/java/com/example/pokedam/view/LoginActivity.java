package com.example.pokedam.view;

import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.pokedam.R;
import com.example.pokedam.data.local.AppDatabase;
import com.example.pokedam.data.local.User;
import com.example.pokedam.utils.SessionManager;

public class LoginActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        // Verificar si ya hay sesión activa
        SessionManager session = new SessionManager(this);
        if (session.getUserId() != -1) {
            startActivity(new Intent(this, MainActivity.class));
            finish();
            return;
        }

        EditText etUser = findViewById(R.id.etUser);
        EditText etPass = findViewById(R.id.etPass);

        // Botón Login
        findViewById(R.id.btnLogin).setOnClickListener(v -> {
            String u = etUser.getText().toString();
            String p = etPass.getText().toString();

            // Consulta a la BD (debe hacerse en hilo secundario idealmente, pero Room permite main thread si se configuró así)
            User user = AppDatabase.getDatabase(this).appDao().login(u, p);

            if (user != null) {
                session.saveUserId(user.userId);
                startActivity(new Intent(this, MainActivity.class));
                finish();
            } else {
                Toast.makeText(this, "Credenciales incorrectas", Toast.LENGTH_SHORT).show();
            }
        });

        // Botón ir a Registro
        findViewById(R.id.btnGoRegister).setOnClickListener(v -> {
            startActivity(new Intent(this, RegisterActivity.class));
        });
    }
}