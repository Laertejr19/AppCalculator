package com.example.appcalculator;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class LoginActivity extends AppCompatActivity {

    private EditText emailLogin, senhaLogin;
    private Button entrar, cadastrar;
    private PessoaDAO dao;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        emailLogin = findViewById(R.id.emailLogin);
        senhaLogin = findViewById(R.id.senhaLogin);
        entrar = findViewById(R.id.entrarBtn);
        cadastrar = findViewById(R.id.cadastrarBtn);

        dao = new PessoaDAO(this);

        entrar.setOnClickListener(v -> login());
        cadastrar.setOnClickListener(v -> startActivity(new Intent(this, RegisterActivity.class)));
    }

    private void login() {
        String email = emailLogin.getText().toString().trim();
        String senha = senhaLogin.getText().toString().trim();

        if (email.isEmpty() || senha.isEmpty()) {
            Toast.makeText(this, "Preencha todos os campos", Toast.LENGTH_SHORT).show();
            return;
        }

        Pessoa p = dao.obterPorEmail(email);
        if (p == null) {
            Toast.makeText(this, "Usuário não encontrado", Toast.LENGTH_SHORT).show();
            return;
        }

        String hash = Utils.hashSHA256(senha);
        if (hash != null && hash.equals(p.getSenhaHash())) {
            Intent it = new Intent(this, CalculadorActivity.class);
            it.putExtra("usuario", p);
            startActivity(it);
            finish();
        } else {
            Toast.makeText(this, "E-mail ou senha incorretos", Toast.LENGTH_SHORT).show();
        }
    }
}