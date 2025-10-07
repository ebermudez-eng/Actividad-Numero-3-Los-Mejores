package app;

import model.*;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        GestorNomina gestor = new GestorNomina();

        Empleado emp1 = new EmpleadoAsalariado("Emanuel", 1, LocalDate.of(2018, 1, 10), 2000000);
        Empleado emp2 = new EmpleadoPorHoras("Ricardo", 2, LocalDate.of(2022, 3, 5), 50000, 45, true);
        Empleado emp3 = new EmpleadoPorComision("Jorge", 3, LocalDate.of(2020, 7, 20), 1500000, 25000000, 0.05);
        Empleado emp4 = new EmpleadoTemporal("Juan", 4, LocalDate.of(2024, 5, 1), 1800000, LocalDate.of(2025, 12, 31));

        gestor.agregarEmpleado(emp1);
        gestor.agregarEmpleado(emp2);
        gestor.agregarEmpleado(emp3);
        gestor.agregarEmpleado(emp4);

        for (GestorNomina.ResultadoNomina resultado : gestor.procesarNomina()) {
            System.out.println("ID: " + resultado.id + ", Nombre: " + resultado.nombre + ", Salario Neto: " + resultado.salarioNeto);
        }
    }
}
