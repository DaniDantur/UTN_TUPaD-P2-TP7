package ejercicio1;

public class Vehiculo {
    String marca;
    String modelo;

    public Vehiculo(String marca, String modelo) {
        this.marca = marca;
        this.modelo = modelo;
    }

    public void mostrarInfo() {
        System.out.println("Modelo: " + modelo + " | Marca: " + marca);
    }
}
