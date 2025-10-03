package app;

import model.Circulo;
import model.Cuadrado;
import model.Forma;
import model.TrianguloEquilatero;

import java.util.ArrayList;

import java.util.ArrayList;

public class Aplicacion {
    public static void main(String[] args) {
        Forma figuras = new Forma();

        figuras.agregarFiguraGeometrica(new Circulo(4));
        figuras.agregarFiguraGeometrica(new Cuadrado( 2));
        figuras.agregarFiguraGeometrica(new TrianguloEquilatero(6));

        figuras.calcular();
    }
}
