package Funcional;

import entidades.Libro;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


public class Caso3_Libro {

    // 1. Listar los títulos de los libros con más de 300 páginas, ordenados alfabéticamente.
    public static List<String> getTitulosLargosOrdenados(List<Libro> libros) {
        return libros.stream()
                .filter(l -> l.getPaginas() > 300)
                .map(Libro::getTitulo)
                .sorted()
                .toList();
    }

    // 2. Calcular el promedio de páginas de todos los libros.
    public static double getPromedioPaginas(List<Libro> libros) {
        return libros.stream()
                .mapToInt(Libro::getPaginas)
                .average()
                .orElse(0);
    }

    // 3. Agrupar los libros por autor y contar cuántos libros tiene cada uno.
    public static Map<String, Long> getConteoLibrosPorAutor(List<Libro> libros) {
        return libros.stream()
                .collect(Collectors.groupingBy(
                        Libro::getAutor,
                        Collectors.counting()
                ));
    }

    // 4. Obtener el libro más caro de la lista.
    public static Libro getLibroMasCaro(List<Libro> libros) {
        return libros.stream()
                .max(Comparator.comparingDouble(Libro::getPrecio))
                .orElse(null);
    }
}