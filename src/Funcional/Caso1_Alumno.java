package Funcional;

import entidades.Alumno;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


public class Caso1_Alumno {

    // 1. Obtener los nombres de los alumnos aprobados (nota ≥ 7) en mayúsculas y ordenados.
    public static List<String> getAprobadosOrdenados(List<Alumno> alumnos) {
        return alumnos.stream()
                .filter(a -> a.getNota() >= 7)
                .map(a -> a.getNombre().toUpperCase())
                .sorted()
                .toList();
    }

    // 2. Calcular el promedio general de notas.
    public static double getPromedioGeneral(List<Alumno> alumnos) {
        return alumnos.stream()
                .mapToDouble(Alumno::getNota)
                .average()
                .orElse(0);
    }

    // 3. Agrupar alumnos por curso usando Collectors.groupingBy().
    public static Map<String, List<Alumno>> agruparPorCurso(List<Alumno> alumnos) {
        return alumnos.stream()
                .collect(Collectors.groupingBy(Alumno::getCurso));
    }

    // 4. Obtener los 3 mejores promedios.
    public static List<Alumno> getTop3Mejores(List<Alumno> alumnos) {
        return alumnos.stream()
                .sorted(Comparator.comparingDouble(Alumno::getNota).reversed())
                .limit(3)
                .toList();
    }
}