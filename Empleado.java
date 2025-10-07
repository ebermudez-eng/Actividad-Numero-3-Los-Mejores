package model;
/**
 * Clase abstracta base para todos los tipos de empleados.
 * Define los métodos principales para el cálculo de nómina.
 */
import java.time.LocalDate;

/**
 * Clase abstracta base para todos los tipos de empleados.
 * Define los métodos principales para el cálculo de nómina.
 */
public abstract class Empleado {
    protected String nombre;
    protected int id;
    protected LocalDate fechaIngreso;

    /**
     * Constructor base para empleados.
     * @param nombre Nombre del empleado
     * @param id Identificador único
     * @param fechaIngreso Fecha de ingreso a la empresa
     */
    public Empleado(String nombre, int id, LocalDate fechaIngreso) {
        this.nombre = nombre;
        this.id = id;
        this.fechaIngreso = fechaIngreso;
    }

    /**
     * Calcula el salario bruto del empleado.
     * @return Salario bruto
     */
    public abstract double calcularSalario();

    /**
     * Calcula los beneficios adicionales del empleado.
     * @return Total de beneficios
     */
    public abstract double calcularBeneficios();

    /**
     * Calcula las deducciones obligatorias sobre el salario bruto.
     * @param salarioBruto Salario bruto antes de deducciones
     * @return Total de deducciones
     */
    public abstract double calcularDeducciones(double salarioBruto);

    /**
     * Calcula el salario neto del empleado (bruto + beneficios - deducciones).
     * Nunca retorna un valor negativo.
     * @return Salario neto
     */
    public double calcularSalarioNeto() {
        double salarioBruto = calcularSalario() + calcularBeneficios();
        double deducciones = calcularDeducciones(salarioBruto);
        double salarioNeto = salarioBruto - deducciones;
        return Math.max(salarioNeto, 0);
    }

    /**
     * Obtiene el nombre del empleado.
     * @return Nombre
     */
    public String getNombre() { return nombre; }

    /**
     * Obtiene el identificador único del empleado.
     * @return ID
     */
    public int getId() { return id; }

    /**
     * Obtiene la fecha de ingreso del empleado.
     * @return Fecha de ingreso
     */
    public LocalDate getFechaIngreso() { return fechaIngreso; }
}
