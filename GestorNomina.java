package model;
/**
 * Clase que gestiona la nómina de todos los empleados.
 * Permite agregar empleados y procesar la nómina.
 */
import java.util.ArrayList;
import java.util.List;

/**
 * Clase que gestiona la nómina de todos los empleados.
 * Permite agregar empleados y procesar la nómina.
 */
public class GestorNomina {
    private List<Empleado> empleados;

    /**
     * Constructor de GestorNomina.
     * Inicializa la lista de empleados.
     */
    public GestorNomina() {
        empleados = new ArrayList<>();
    }

    /**
     * Agrega un empleado a la nómina.
     * @param empleado Empleado a agregar
     */
    public void agregarEmpleado(Empleado empleado) {
        empleados.add(empleado);
    }

    /**
     * Procesa la nómina de todos los empleados y retorna los resultados.
     * @return Lista de resultados de nómina
     */
    public List<ResultadoNomina> procesarNomina() {
        List<ResultadoNomina> resultados = new ArrayList<>();
        for (Empleado empleado : empleados) {
            double salarioNeto = empleado.calcularSalarioNeto();
            if (!ValidadorEmpleado.validarSalarioNeto(salarioNeto)) {
                throw new IllegalArgumentException("Salario neto negativo para empleado " + empleado.getNombre());
            }
            resultados.add(new ResultadoNomina(empleado.getId(), empleado.getNombre(), salarioNeto));
        }
        return resultados;
    }

    /**
     * Clase interna para almacenar el resultado de la nómina de un empleado.
     */
    public static class ResultadoNomina {
        public int id;
        public String nombre;
        public double salarioNeto;
        /**
         * Constructor de ResultadoNomina.
         * @param id Identificador del empleado
         * @param nombre Nombre del empleado
         * @param salarioNeto Salario neto calculado
         */
        public ResultadoNomina(int id, String nombre, double salarioNeto) {
            this.id = id;
            this.nombre = nombre;
            this.salarioNeto = salarioNeto;
        }
    }
}
