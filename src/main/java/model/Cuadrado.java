package model;

import java.util.ArrayList;

public class Cuadrado extends Forma implements Figura{
    private double lado;

    public Cuadrado(double lado) {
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
        double area = Math.pow(getLado(),2);
        return area;
    }

    @Override
    public double calcularPerimetro() {
        double perimetro = 4*getLado();
        return perimetro;
    }
}
