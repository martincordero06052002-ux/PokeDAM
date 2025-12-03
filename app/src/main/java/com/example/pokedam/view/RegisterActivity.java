package com.example.pokedam.view;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.pokedam.R;
import com.example.pokedam.data.local.AppDao;
import com.example.pokedam.data.local.AppDatabase;
import com.example.pokedam.data.local.User;

public class RegisterActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        EditText etUser = findViewById(R.id.etRegUser);
        EditText etPass = findViewById(R.id.etRegPass);
        AppDao dao = AppDatabase.getDatabase(this).appDao();

        findViewById(R.id.btnConfirmRegister).setOnClickListener(v -> {
            String user = etUser.getText().toString().trim();
            String pass = etPass.getText().toString().trim();

            if (user.isEmpty() || pass.isEmpty()) return;

            if (dao.checkUserExists(user) != null) {
                Toast.makeText(this, "El usuario ya existe", Toast.LENGTH_SHORT).show();
            } else {
                User newUser = new User();
                newUser.username = user;
                newUser.password = pass;
                dao.insertUser(newUser);
                Toast.makeText(this, "Registrado. Ahora inicia sesión.", Toast.LENGTH_SHORT).show();
                finish(); // Vuelve atrás
            }
        });
    }
}