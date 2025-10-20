package com.example.appcalculator;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class RegisterActivity extends AppCompatActivity {

    private EditText nomeInput, emailInput, senhaInput;
    private Button cadastrarBtn;
    private PessoaDAO dao;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        nomeInput = findViewById(R.id.nomeInput);
        emailInput = findViewById(R.id.emailInput);
        senhaInput = findViewById(R.id.senhaInput);
        cadastrarBtn = findViewById(R.id.cadastrarBtn);

        dao = new PessoaDAO(this);

        cadastrarBtn.setOnClickListener(v -> {
            String nome = nomeInput.getText().toString().trim();
            String email = emailInput.getText().toString().trim();
            String senha = senhaInput.getText().toString();

            if (nome.isEmpty() || nome.length() > 80) {
                Toast.makeText(this, "Nome inválido", Toast.LENGTH_SHORT).show();
                return;
            }
            if (email.isEmpty() || !android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                Toast.makeText(this, "E-mail inválido", Toast.LENGTH_SHORT).show();
                return;
            }
            if (senha.length() < 6) {
                Toast.makeText(this, "Senha deve ter pelo menos 6 caracteres", Toast.LENGTH_SHORT).show();
                return;
            }
            if (dao.obterPorEmail(email) != null) {
                Toast.makeText(this, "E-mail já cadastrado", Toast.LENGTH_SHORT).show();
                return;
            }

            String hash = Utils.hashSHA256(senha);
            Pessoa p = new Pessoa(nome, email, hash);
            dao.inserir(p);
            Toast.makeText(this, "Cadastro realizado", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}