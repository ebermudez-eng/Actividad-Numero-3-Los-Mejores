package model;
/**
 * Representa un empleado que cobra por horas trabajadas.
 * Aplica reglas de horas extra y fondo de ahorro.
 */
import java.time.LocalDate;

/**
 * Representa un empleado que cobra por horas trabajadas.
 * Aplica reglas de horas extra y fondo de ahorro.
 */
public class EmpleadoPorHoras extends Empleado {
    private double tarifaHora;
    private double horasTrabajadas;
    private boolean fondoAhorro;

    /**
     * Constructor de EmpleadoPorHoras.
     * @param nombre Nombre del empleado
     * @param id Identificador único
     * @param fechaIngreso Fecha de ingreso
     * @param tarifaHora Tarifa base por hora
     * @param horasTrabajadas Total de horas trabajadas
     * @param fondoAhorro Indica si tiene fondo de ahorro
     */
    public EmpleadoPorHoras(String nombre, int id, LocalDate fechaIngreso, double tarifaHora, double horasTrabajadas, boolean fondoAhorro) {
        super(nombre, id, fechaIngreso);
        this.tarifaHora = tarifaHora;
        this.horasTrabajadas = Math.max(0, horasTrabajadas);
        this.fondoAhorro = fondoAhorro;
    }

    /**
     * Calcula el salario según horas normales y horas extra.
     * @return Salario bruto
     */
    @Override
    public double calcularSalario() {
        double horasNormales = Math.min(horasTrabajadas, 40);
        double horasExtra = Math.max(0, horasTrabajadas - 40);
        return horasNormales * tarifaHora + horasExtra * tarifaHora * 1.5;
    }

    /**
     * Calcula el beneficio de fondo de ahorro si aplica.
     * @return Total de beneficios
     */
    @Override
    public double calcularBeneficios() {
        int antiguedad = LocalDate.now().getYear() - fechaIngreso.getYear();
        if (antiguedad > 1 && fondoAhorro) {
            return calcularSalario() * 0.02;
        }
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
