package com.example.appcalculator;

public class SalarioPresenter {

    private SalarioModel model;
    private SalarioView view;

    public SalarioPresenter(SalarioView view) {
        this.view = view;
        this.model = new SalarioModel();
    }

    public void calcular(String nome, String salarioStr, String filhosStr, String sexo) {
        if (nome == null || nome.trim().isEmpty() || nome.length() > 80) {
            view.mostrarErro("Nome inválido");
            return;
        }
        double salario;
        int filhos;
        try {
            salario = Double.parseDouble(salarioStr);
        } catch (Exception e) {
            view.mostrarErro("Salário inválido");
            return;
        }
        try {
            filhos = Integer.parseInt(filhosStr);
        } catch (Exception e) {
            view.mostrarErro("Número de filhos inválido");
            return;
        }
        if (salario <= 0 || salario > 1000000) {
            view.mostrarErro("Salário fora do intervalo");
            return;
        }
        if (filhos < 0) {
            view.mostrarErro("Número de filhos inválido");
            return;
        }
        if (sexo == null || (!sexo.equalsIgnoreCase("Masculino") && !sexo.equalsIgnoreCase("Feminino"))) {
            view.mostrarErro("Selecione o sexo");
            return;
        }

        double inss = model.calcularINSS(salario);
        double ir = model.calcularIR(salario);
        double familia = model.calcularFamilia(salario, filhos);
        double liquido = model.calcularLiquido(salario, inss, ir, familia);
        String tratamento = sexo.equalsIgnoreCase("Feminino") ? "Sra." : "Sr.";

        String resultado = tratamento + " " + nome + "\n" +
                "Salário Bruto: R$ " + String.format("%.2f", salario) + "\n" +
                "Desconto INSS: R$ " + String.format("%.2f", inss) + "\n" +
                "Desconto IR: R$ " + String.format("%.2f", ir) + "\n" +
                (familia > 0 ? "Salário-Família: R$ " + String.format("%.2f", familia) + "\n" : "") +
                "Salário Líquido: R$ " + String.format("%.2f", liquido);

        view.mostrarResultado(resultado);
    }
}