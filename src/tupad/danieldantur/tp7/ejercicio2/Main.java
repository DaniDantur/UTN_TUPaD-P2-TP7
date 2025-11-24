package ejercicio2;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Figura> figuras = new ArrayList<>();
        figuras.add(new Rectangulo("Rectángulo 1", 5, 10));
        figuras.add(new Circulo("Círculo 1", 7));
        figuras.add(new Rectangulo("Rectángulo 2", 3, 8));

        for (Figura figura : figuras) {
            System.out.println("Figura: " + figura.getNombre() + ", Área: " + figura.calcularArea());
        }
    }
}
