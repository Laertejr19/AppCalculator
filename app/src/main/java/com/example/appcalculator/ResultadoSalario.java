package com.example.appcalculator;

public class ResultadoSalario {
    public String tratamento;
    public double bruto, inss, ir, familia, liquido;

    public ResultadoSalario(String tratamento, double bruto, double inss, double ir, double familia, double liquido){
        this.tratamento = tratamento;
        this.bruto = bruto;
        this.inss = inss;
        this.ir = ir;
        this.familia = familia;
        this.liquido = liquido;
    }
}
