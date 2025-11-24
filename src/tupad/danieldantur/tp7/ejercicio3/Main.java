package ejercicio3;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Empleado> empleados = new ArrayList<>();
        empleados.add(new EmpleadoPlanta());
        empleados.add(new EmpleadoPlanta());
        empleados.add(new EmpleadoTemporal());
        empleados.add(new EmpleadoTemporal());

        int i = 0;
        System.out.println("Sueldos:");
        for (Empleado empleado : empleados) {
            System.out.println(i + "º empleado: " + empleado.calcularSueldo(empleado));
            i++;
        }
    }
}
