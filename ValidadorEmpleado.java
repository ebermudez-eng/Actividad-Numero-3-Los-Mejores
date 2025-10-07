package model;
/**
 * Clase utilitaria para validar reglas de negocio de empleados.
 */

/**
 * Clase utilitaria para validar reglas de negocio de empleados.
 */
public class ValidadorEmpleado {
    /**
     * Valida que el salario neto no sea negativo.
     * @param salarioNeto Salario neto calculado
     * @return true si es válido, false si es negativo
     */
    public static boolean validarSalarioNeto(double salarioNeto) {
        return salarioNeto >= 0;
    }

    /**
     * Valida que las horas trabajadas no sean negativas.
     * @param horas Horas trabajadas
     * @return true si es válido, false si es negativo
     */
    public static boolean validarHorasTrabajadas(double horas) {
        return horas >= 0;
    }

    /**
     * Valida que las ventas no sean negativas.
     * @param ventas Total de ventas
     * @return true si es válido, false si es negativo
     */
    public static boolean validarVentas(double ventas) {
        return ventas >= 0;
    }
}
