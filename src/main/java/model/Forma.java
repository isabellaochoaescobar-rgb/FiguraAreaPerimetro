package model;

import java.util.ArrayList;

public class Forma {
    private String color;
    private ArrayList<Figura> figurasGeometricas;

    public Forma() {
        this.figurasGeometricas = new ArrayList<>();
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public ArrayList<Figura> getFigurasGeometricas() {
        return figurasGeometricas;
    }

    public void setFigurasGeometricas(ArrayList<Figura> figurasGeometricas) {
        this.figurasGeometricas = figurasGeometricas;
    }

    public void agregarFiguraGeometrica(Figura figura){
        this.figurasGeometricas.add(figura);
    }

    public void calcular(){
        for(Figura figuras : figurasGeometricas){
            double area = figuras.calcularArea();
            double perimetro = figuras.calcularPerimetro();
            System.out.println("Area:"+area);
            System.out.println("Perimetro:"+perimetro);
        }
    }


}
