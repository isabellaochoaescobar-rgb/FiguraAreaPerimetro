package model;

import java.util.ArrayList;

public class TrianguloEquilatero extends Forma implements Figura {
    private double lado;

    public TrianguloEquilatero(double lado) {
        this.lado = lado;
    }

    public double getLado() {
        return lado;
    }

    public void setLado(double lado) {
        this.lado = lado;
    }

    @Override
    public double calcularArea() {
        double area = Math.pow(lado,2)*Math.sqrt(3)/4;
        return area;
    }

    @Override
    public double calcularPerimetro() {
        double perimetro = 3*getLado();
        return perimetro;
    }
}
