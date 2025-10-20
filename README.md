# 🧮 App Calculator

Aplicativo Android simples desenvolvido em **Java + XML** no **Android Studio**, que permite ao usuário realizar cálculos matemáticos básicos como soma, subtração, multiplicação e divisão.  
Projeto criado como parte dos estudos de **desenvolvimento mobile nativo** e para praticar operações matemáticas no Android.

---

## 🧠 Sobre o Projeto

O **App Calculator** oferece uma interface onde o usuário pode inserir números e selecionar operações matemáticas. Ao clicar no botão de igual, o aplicativo exibe o resultado da operação.  
O objetivo é demonstrar como implementar uma calculadora simples em um aplicativo Android.

---

## 🛠️ Tecnologias Utilizadas

| Categoria         | Ferramenta                         |
|-------------------|------------------------------------|
| IDE               | Android Studio                     |
| Linguagem         | Java                               |
| Layouts           | XML                                |
| Versão mínima Android | API 21 (Android 5.0)             |
| Estrutura de UI   | ConstraintLayout / LinearLayout    |

---

## 📱 Estrutura do Projeto

```
app/
 ├── java/
 │    └── br/ulbra/appcalculator/
 │         └── MainActivity.java
 ├── res/
 │    ├── layout/
 │    │     └── activity_main.xml
 │    ├── drawable/
 │    │     └── (ícones ou imagens do app)
 │    └── values/
 │          └── strings.xml
 └── AndroidManifest.xml
```

---

## ➕ Lógica de Cálculo

```java
EditText edtEntrada = findViewById(R.id.edtEntrada);
Button btnSoma = findViewById(R.id.btnSoma);
Button btnSubtracao = findViewById(R.id.btnSubtracao);
Button btnMultiplicacao = findViewById(R.id.btnMultiplicacao);
Button btnDivisao = findViewById(R.id.btnDivisao);
Button btnIgual = findViewById(R.id.btnIgual);
TextView txtResultado = findViewById(R.id.txtResultado);

btnSoma.setOnClickListener(v -> {
    // Lógica para soma
});

btnSubtracao.setOnClickListener(v -> {
    // Lógica para subtração
});

btnMultiplicacao.setOnClickListener(v -> {
    // Lógica para multiplicação
});

btnDivisao.setOnClickListener(v -> {
    // Lógica para divisão
});

btnIgual.setOnClickListener(v -> {
    // Lógica para calcular o resultado
    txtResultado.setText(resultado);
});
```

---

## 🏗️ Funcionalidades Implementadas

✅ Entrada de números pelo teclado numérico  
✅ Botões para operações básicas (soma, subtração, multiplicação, divisão)  
✅ Exibição do resultado da operação  
✅ Interface simples e funcional  
✅ Código comentado para entendimento  

---

## 💡 Possíveis Melhorias

- Implementar suporte para operações mais avançadas (potência, raiz quadrada, etc.)  
- Adicionar histórico de cálculos realizados  
- Implementar funcionalidade de copiar e colar resultados  
- Criar temas escuro e claro para a interface  
- Adicionar suporte para diferentes idiomas (internacionalização)  

---

## 👩‍💻 Autor

**Nome:** *Laerte Ferraz da Silva Júnior*  
**Instituição:** *Curso Técnico em Informática – Escola Ulbra São Lucas*  
**Disciplina:** *Desenvolvimento Mobile Android*  
**Professor:** *Jeferson Leon*  

---

## 📚 Licença

Projeto desenvolvido para fins **educacionais**.  
Livre para uso e modificação, desde que mantidos os créditos ao autor.

---

> “A melhor forma de aprender é construindo. Então... bora codar!”
