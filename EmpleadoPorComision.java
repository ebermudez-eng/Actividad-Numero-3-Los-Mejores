package model;
/**
 * Representa un empleado que recibe salario base más comisión por ventas.
 * Aplica bono adicional si supera el umbral de ventas.
 */
import java.time.LocalDate;

/**
 * Representa un empleado que recibe salario base más comisión por ventas.
 * Aplica bono adicional si supera el umbral de ventas.
 */
public class EmpleadoPorComision extends Empleado {
    private double salarioBase;
    private double ventas;
    private double porcentajeComision;

    /**
     * Constructor de EmpleadoPorComision.
     * @param nombre Nombre del empleado
     * @param id Identificador único
     * @param fechaIngreso Fecha de ingreso
     * @param salarioBase Salario base mensual
     * @param ventas Total de ventas realizadas
     * @param porcentajeComision Porcentaje de comisión sobre ventas
     */
    public EmpleadoPorComision(String nombre, int id, LocalDate fechaIngreso, double salarioBase, double ventas, double porcentajeComision) {
        super(nombre, id, fechaIngreso);
        this.salarioBase = salarioBase;
        this.ventas = Math.max(0, ventas);
        this.porcentajeComision = porcentajeComision;
    }

    /**
     * Calcula el salario base más comisión por ventas.
     * @return Salario bruto
     */
    @Override
    public double calcularSalario() {
        return salarioBase + ventas * porcentajeComision;
    }

    /**
     * Calcula los beneficios: bono por ventas altas y bono alimentación.
     * @return Total de beneficios
     */
    @Override
    public double calcularBeneficios() {
        double bono = ventas > 20000000 ? ventas * 0.03 : 0;
        double bonoAlimentacion = 1000000;
        return bono + bonoAlimentacion;
    }

    /**
     * Calcula las deducciones obligatorias.
     * @param salarioBruto Salario bruto
     * @return Total de deducciones
     */
    @Override
    public double calcularDeducciones(double salarioBruto) {
        return salarioBruto * 0.04 + salarioBruto * 0.03;
    }
}
