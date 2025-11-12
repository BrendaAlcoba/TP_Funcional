package Funcional;

import entidades.Empleado;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


public class Caso4_Empleado {

    // 1. Obtener la lista de empleados cuyo salario sea mayor a 2000, ordenados por salario descendente.
    public static List<Empleado> getEmpleadosBienPagos(List<Empleado> empleados) {
        return empleados.stream()
                .filter(e -> e.getSalario() > 2000)
                .sorted(Comparator.comparingDouble(Empleado::getSalario).reversed())
                .toList();
    }

    // 2. Calcular el salario promedio general.
    public static double getSalarioPromedioGeneral(List<Empleado> empleados) {
        return empleados.stream()
                .mapToDouble(Empleado::getSalario)
                .average()
                .orElse(0);
    }

    // 3. Agrupar los empleados por departamento y calcular la suma de salarios de cada uno.
    public static Map<String, Double> getSumaSalariosPorDepartamento(List<Empleado> empleados) {
        return empleados.stream()
                .collect(Collectors.groupingBy(
                        Empleado::getDepartamento,
                        Collectors.summingDouble(Empleado::getSalario)
                ));
    }

    // 4. Obtener los nombres de los 2 empleados más jóvenes.
    public static List<String> getDosEmpleadosMasJovenes(List<Empleado> empleados) {
        return empleados.stream()
                .sorted(Comparator.comparingInt(Empleado::getEdad))
                .limit(2)
                .map(Empleado::getNombre)
                .toList();
    }
}