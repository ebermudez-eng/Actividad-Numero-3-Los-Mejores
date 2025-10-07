package test;

import model.*;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

public class NominaTest {
    @Test
    public void testEmpleadoAsalariadoBono() {
        LocalDate fechaIngreso = LocalDate.now().minusYears(6);
        EmpleadoAsalariado emp = new EmpleadoAsalariado("Juan", 1, fechaIngreso, 2000000);
        double salarioNeto = emp.calcularSalarioNeto();
        assertTrue(salarioNeto > 0);
        assertEquals(1200000, emp.calcularBeneficios(), 0.01);
    }

    @Test
    public void testEmpleadoPorHorasExtra() {
        LocalDate fechaIngreso = LocalDate.now().minusYears(2);
        EmpleadoPorHoras emp = new EmpleadoPorHoras("Ana", 2, fechaIngreso, 50000, 45, true);
        double salario = emp.calcularSalario();
        assertEquals(40*50000 + 5*50000*1.5, salario, 0.01);
        assertTrue(emp.calcularBeneficios() > 0);
    }

    @Test
    public void testEmpleadoPorComisionBono() {
        LocalDate fechaIngreso = LocalDate.now().minusYears(3);
        EmpleadoPorComision emp = new EmpleadoPorComision("Luis", 3, fechaIngreso, 1500000, 25000000, 0.05);
        assertTrue(emp.calcularBeneficios() > 1000000);
        assertTrue(emp.calcularSalarioNeto() > 0);
    }

    @Test
    public void testEmpleadoTemporal() {
        LocalDate fechaIngreso = LocalDate.now().minusYears(1);
        LocalDate fechaFin = LocalDate.now().plusDays(30);
        EmpleadoTemporal emp = new EmpleadoTemporal("Sofia", 4, fechaIngreso, 1800000, fechaFin);
        assertEquals(0, emp.calcularBeneficios(), 0.01);
        assertTrue(emp.calcularSalarioNeto() > 0);
    }

    @Test
    public void testValidaciones() {
        assertTrue(ValidadorEmpleado.validarSalarioNeto(1000));
        assertFalse(ValidadorEmpleado.validarSalarioNeto(-1));
        assertTrue(ValidadorEmpleado.validarHorasTrabajadas(10));
        assertFalse(ValidadorEmpleado.validarHorasTrabajadas(-5));
        assertTrue(ValidadorEmpleado.validarVentas(0));
        assertFalse(ValidadorEmpleado.validarVentas(-100));
    }
}
