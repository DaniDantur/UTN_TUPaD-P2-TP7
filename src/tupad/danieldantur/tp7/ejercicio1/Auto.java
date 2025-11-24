package ejercicio1;

public class Auto extends Vehiculo{
    int cantidadPuertas;

    public Auto(String marca, String modelo, int cantidadPuertas) {
        super(marca, modelo);
        this.cantidadPuertas = cantidadPuertas;
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Modelo: " + modelo + " | Marca: " + marca + " | Puertas: " + cantidadPuertas);
    }
}
