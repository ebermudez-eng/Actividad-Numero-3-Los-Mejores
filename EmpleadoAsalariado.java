package model;
/**
 * Representa un empleado asalariado con salario fijo mensual.
 * Aplica bono por antigüedad y bono de alimentación según reglas de negocio.
 */
import java.time.LocalDate;


public class EmpleadoAsalariado extends Empleado {
    /**
     * Salario mensual fijo del empleado.
     */
    private double salarioMensual;

    /**
     * Constructor de EmpleadoAsalariado.
     * @param nombre Nombre del empleado
     * @param id Identificador único
     * @param fechaIngreso Fecha de ingreso a la empresa
     * @param salarioMensual Salario mensual fijo
     */
    public EmpleadoAsalariado(String nombre, int id, LocalDate fechaIngreso, double salarioMensual) {
        super(nombre, id, fechaIngreso);
        this.salarioMensual = salarioMensual;
    }

    /**
     * Retorna el salario mensual fijo.
     * @return Salario mensual
     */
    @Override
    public double calcularSalario() {
        return salarioMensual;
    }

    /**
     * Calcula los beneficios: bono por antigüedad (>5 años) y bono alimentación.
     * @return Total de beneficios
     */
    @Override
    public double calcularBeneficios() {
        int antiguedad = LocalDate.now().getYear() - fechaIngreso.getYear();
        double bono = antiguedad > 5 ? salarioMensual * 0.1 : 0;
        double bonoAlimentacion = 1000000;
        return bono + bonoAlimentacion;
    }

    /**
     * Calcula las deducciones obligatorias: seguro social, pensión y ARL.
     * @param salarioBruto Salario bruto antes de deducciones
     * @return Total de deducciones
     */
    @Override
    public double calcularDeducciones(double salarioBruto) {
        return salarioBruto * 0.04 + salarioBruto * 0.03;
    }
}
