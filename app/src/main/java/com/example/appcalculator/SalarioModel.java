package com.example.appcalculator;

public class SalarioModel {

    public double calcularINSS(double salario) {
        if (salario <= 1212.00) return salario * 0.075;
        if (salario <= 2427.35) return salario * 0.09;
        if (salario <= 3641.03) return salario * 0.12;
        return salario * 0.14;
    }

    public double calcularIR(double salario) {
        if (salario <= 1903.98) return 0.0;
        if (salario <= 2826.65) return salario * 0.075;
        if (salario <= 3751.05) return salario * 0.15;
        return salario * 0.225;
    }

    public double calcularFamilia(double salario, int filhos) {
        if (salario <= 1212.00) return 56.47 * filhos;
        return 0.0;
    }

    public double calcularLiquido(double salario, double inss, double ir, double familia) {
        return salario - inss - ir + familia;
    }
}