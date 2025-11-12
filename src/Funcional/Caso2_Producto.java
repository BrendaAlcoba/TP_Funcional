package Funcional;

import entidades.Producto;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


public class Caso2_Producto {

    // 1. Listar los productos con precio mayor a 100, ordenados por precio descendente.
    public static List<Producto> getProductosCarosOrdenados(List<Producto> productos) {
        return productos.stream()
                .filter(p -> p.getPrecio() > 100)
                .sorted(Comparator.comparingDouble(Producto::getPrecio).reversed())
                .toList();
    }

    // 2. Agrupar productos por categoría y calcular el stock total.
    public static Map<String, Integer> getStockPorCategoria(List<Producto> productos) {
        return productos.stream()
                .collect(Collectors.groupingBy(
                        Producto::getCategoría,
                        Collectors.summingInt(Producto::getStock)
                ));
    }

    // 3. Generar un String separando con ";" cada producto que contenga nombre y precio.
    public static String getStringListaProductos(List<Producto> productos) {
        return productos.stream()
                .map(p -> p.getNombre() + " $" + p.getPrecio())
                .collect(Collectors.joining("; "));
    }

    // 4a. Calcular el precio promedio general
    public static double getPrecioPromedioGeneral(List<Producto> productos) {
        return productos.stream()
                .mapToDouble(Producto::getPrecio)
                .average()
                .orElse(0);
    }

    // 4b. Calcular el precio promedio por categoría.
    public static Map<String, Double> getPrecioPromedioPorCategoria(List<Producto> productos) {
        return productos.stream()
                .collect(Collectors.groupingBy(
                        Producto::getCategoría,
                        Collectors.averagingDouble(Producto::getPrecio)
                ));
    }
}