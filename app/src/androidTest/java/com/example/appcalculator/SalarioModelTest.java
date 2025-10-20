package com.example.appcalculator;

import org.junit.Test;
import static org.junit.Assert.*;

public class SalarioModelTest {

    @Test
    public void testCalculosExemplo1() {
        SalarioModel m = new SalarioModel();
        double salario = 1000.0;
        double inss = m.calcularINSS(salario);
        double ir = m.calcularIR(salario);
        double familia = m.calcularFamilia(salario, 2);
        double liquido = m.calcularLiquido(salario, inss, ir, familia);

        assertEquals(75.0, inss, 0.01);
        assertEquals(0.0, ir, 0.01);
        assertEquals(112.94, familia, 0.01);
        assertEquals(1037.94, liquido, 0.01);
    }

    @Test
    public void testCalculosExemplo2() {
        SalarioModel m = new SalarioModel();
        double salario = 3000.0;
        double inss = m.calcularINSS(salario);
        double ir = m.calcularIR(salario);
        double familia = m.calcularFamilia(salario, 0);
        double liquido = m.calcularLiquido(salario, inss, ir, familia);

        assertEquals(360.0, inss, 0.01);
        assertEquals(450.0, ir, 0.01);
        assertEquals(0.0, familia, 0.01);
        assertEquals(2190.0, liquido, 0.01);
    }
}