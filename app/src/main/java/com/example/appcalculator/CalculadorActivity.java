package com.example.appcalculator;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

public class CalculadorActivity extends AppCompatActivity implements SalarioView {

    private EditText nomeInput, salarioInput, filhosInput;
    private RadioGroup sexoGrupo;
    private TextView resultadoTv;
    private Button calcularBtn, novoCalculoBtn, voltarBtn;
    private SalarioPresenter presenter;
    private Pessoa usuario;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_calculadora);

        nomeInput = findViewById(R.id.nomeCalc);
        salarioInput = findViewById(R.id.salarioCalc);
        filhosInput = findViewById(R.id.filhosCalc);
        sexoGrupo = findViewById(R.id.sexoCalc);
        resultadoTv = findViewById(R.id.resultadoCalc);
        calcularBtn = findViewById(R.id.calcBtn);
        novoCalculoBtn = findViewById(R.id.novoBtn);
        voltarBtn = findViewById(R.id.voltarBtn);

        presenter = new SalarioPresenter(this);

        usuario = (Pessoa) getIntent().getSerializableExtra("usuario");
        if (usuario != null) nomeInput.setText(usuario.getNome());

        calcularBtn.setOnClickListener(v -> {
            int id = sexoGrupo.getCheckedRadioButtonId();
            RadioButton rb = id != -1 ? findViewById(id) : null;
            String sexo = rb != null ? rb.getText().toString() : null;
            presenter.calcular(nomeInput.getText().toString(), salarioInput.getText().toString(), filhosInput.getText().toString(), sexo);
        });

        novoCalculoBtn.setOnClickListener(v -> {
            salarioInput.setText("");
            filhosInput.setText("");
            sexoGrupo.clearCheck();
            resultadoTv.setText("");
        });

        voltarBtn.setOnClickListener(v -> finish());
    }

    @Override
    public void mostrarResultado(String texto) {
        resultadoTv.setText(texto);
    }

    @Override
    public void mostrarErro(String mensagem) {
        Toast.makeText(this, mensagem, Toast.LENGTH_SHORT).show();
    }
}
