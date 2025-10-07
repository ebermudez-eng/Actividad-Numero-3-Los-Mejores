package model;
/**
 * Representa un empleado temporal con contrato definido.
 * No recibe beneficios adicionales.
 */
import java.time.LocalDate;

/**
 * Representa un empleado temporal con contrato definido.
 * No recibe beneficios adicionales.
 */
public class EmpleadoTemporal extends Empleado {
    private double salarioMensual;
    private LocalDate fechaFinContrato;

    /**
     * Constructor de EmpleadoTemporal.
     * @param nombre Nombre del empleado
     * @param id Identificador único
     * @param fechaIngreso Fecha de ingreso
     * @param salarioMensual Salario mensual fijo
     * @param fechaFinContrato Fecha de finalización de contrato
     */
    public EmpleadoTemporal(String nombre, int id, LocalDate fechaIngreso, double salarioMensual, LocalDate fechaFinContrato) {
        super(nombre, id, fechaIngreso);
        this.salarioMensual = salarioMensual;
        this.fechaFinContrato = fechaFinContrato;
    }

    /**
     * Retorna el salario mensual fijo.
     * @return Salario bruto
     */
    @Override
    public double calcularSalario() {
        return salarioMensual;
    }

    /**
     * No aplica beneficios adicionales para empleados temporales.
     * @return 0
     */
    @Override
    public double calcularBeneficios() {
        return 0;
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
