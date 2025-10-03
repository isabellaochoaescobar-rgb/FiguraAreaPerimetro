package model;

import java.util.ArrayList;

public class Circulo extends Forma implements Figura{
    private double radio;

    public Circulo(double radio) {
        this.radio = radio;
    }

    public double getRadio() {
        return radio;
    }

    public void setRadio(double radio) {
        this.radio = radio;
    }

    @Override
    public double calcularArea() {
        double area = Math.PI* Math.pow(getRadio(),2);
        return area;
    }

    @Override
    public double calcularPerimetro() {
        double perimetro = 2*Math.PI* getRadio();
        return perimetro;
    }
}
