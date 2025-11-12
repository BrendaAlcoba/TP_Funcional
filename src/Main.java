import entidades.*;
import Funcional.*;
import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {

        // Datos para Caso 1
        List<Alumno> alumnos = List.of(
                new Alumno("Bianca", "Lengua", 7.2),
                new Alumno("Pablo", "Matemática", 6.0),
                new Alumno("Laura", "Programación", 10.0),
                new Alumno("Lucas", "Programación", 8.5),
                new Alumno("Maira", "Matemática", 5.0),
                new Alumno("Antonio", "Lengua", 8.9)
        );

        // Datos para Caso 2
        List<Producto> productos = List.of(
                new Producto("Teclado", "Periféricos", 150.0, 10),
                new Producto("Mouse", "Periféricos", 80.0, 15),
                new Producto("Monitor", "Pantallas", 300.0, 5),
                new Producto("Notebook", "Computadoras", 1200.0, 3),
                new Producto("Auriculares", "Audio", 110.0, 8),
                new Producto("Parlante", "Audio", 200.0, 7)
        );

        // Datos para Caso 3
        List<Libro> libros = List.of(
                new Libro("Rebelión en la granja", "George Orwell", 112, 10.99),
                new Libro("Un Mundo Feliz", "Aldous Huxley", 311, 12.99),
                new Libro("Fahrenheit 451", "Ray Bradbury", 249, 20.00),
                new Libro("Crónicas marcianas", "Ray Bradbury", 202, 15.00),
                new Libro("El hombre ilustrado", "Ray Bradbury", 272, 18.00),
                new Libro("El Señor de los Anillos", "J.R.R. Tolkien", 1200, 25.99),
                new Libro("Cien Años de Soledad", "Gabriel García Márquez", 432, 18.75),
                new Libro("Crónica de una muerte anunciada", "Gabriel García Márquez", 190, 13.99),
                new Libro("El amor en los tiempos del cólera", "Gabriel García Márquez", 348, 21.00)
        );

        // Datos para Caso 4
        List<Empleado> empleados = List.of(
                new Empleado("Ana", "Ventas", 500.0, 32),
                new Empleado("Luis", "IT", 2000.0, 45),
                new Empleado("María", "Ventas", 1800.0, 28),
                new Empleado("Carlos", "RRHH", 1500.0, 51),
                new Empleado("Elena", "IT", 4000.0, 39),
                new Empleado("Javier", "Ventas", 3000.0, 42),
                new Empleado("Rocío", "Marketing", 2500.0, 30),
                new Empleado("Tomás", "IT", 1900.0, 25)
        );


        System.out.println("==========================================");
        System.out.println("       TRABAJO PRÁCTICO FUNCIONAL         ");
        System.out.println("==========================================");

        // --- CASO 1: ALUMNOS ---
        System.out.println("\n=== CASO 1: ALUMNOS ===");

        // 1. Aprobados en mayúsculas, ordenados
        List<String> aprobados = Caso1_Alumno.getAprobadosOrdenados(alumnos);
        System.out.println("1. Alumnos aprobados (>=7) y ordenados: " + aprobados);

        // 2. Promedio general
        double promedio = Caso1_Alumno.getPromedioGeneral(alumnos);
        System.out.printf("2. Promedio general de notas: %.2f%n", promedio);

        // 3. Agrupar alumnos por curso
        Map<String, List<Alumno>> agrupadosPorCurso = Caso1_Alumno.agruparPorCurso(alumnos);
        System.out.println("3. Alumnos agrupados por curso: ");
        agrupadosPorCurso.forEach((curso, lista) -> {
            System.out.printf("   • %s: %s%n", curso, lista.stream().map(Alumno::getNombre).collect(Collectors.joining(", ")));
        });

        // 4. Obtener los 3 mejores promedios
        List<Alumno> top3 = Caso1_Alumno.getTop3Mejores(alumnos);
        System.out.println("4. Top 3 mejores promedios:");
        top3.forEach(a -> System.out.printf("   • %s (%.1f)%n", a.getNombre(), a.getNota()));

        // --- CASO 2: PRODUCTOS ---
        System.out.println("\n=== CASO 2: PRODUCTOS ===");

        // 1. Productos con precio > 100, ordenados descendentemente
        List<Producto> caros = Caso2_Producto.getProductosCarosOrdenados(productos);
        System.out.println("1. Productos con precio superior a $100 (descendente):");
        caros.forEach(p -> System.out.printf("   • %s | $%.2f%n", p.getNombre(), p.getPrecio()));

        // 2. Agrupar por categoría y sumar stock
        Map<String, Integer> stockPorCategoria = Caso2_Producto.getStockPorCategoria(productos);
        System.out.println("2. Stock total por categoría: " + stockPorCategoria);

        // 3. Generar un String con nombre y precio, separados por “;”
        List<String> productosFormateados = productos.stream()
                .map(p -> p.getNombre() + " $" + p.getPrecio())
                .toList();

        System.out.println("3. Lista de Productos (formato lista):");
        productosFormateados.forEach(p -> System.out.printf("   • %s%n", p));
        // 4. Precio promedio general y por categoría
        double promedioGeneralProducto = Caso2_Producto.getPrecioPromedioGeneral(productos);
        System.out.printf("4a. Precio promedio general: $%.2f%n", promedioGeneralProducto);

        Map<String, Double> promedioPorCategoria = Caso2_Producto.getPrecioPromedioPorCategoria(productos);
        System.out.println("4b. Precio promedio por categoría:");
        promedioPorCategoria.forEach((cat, prom) ->
                System.out.printf("   • %-12s → $%.2f%n", cat, prom)
        );
        // --- CASO 3: LIBROS ---
        System.out.println("\n=== CASO 3: LIBROS ===");

        // 1. Libros con más de 300 páginas, ordenados
        List<String> largos = Caso3_Libro.getTitulosLargosOrdenados(libros);
        System.out.println("1. Títulos con más de 300 páginas: " + largos);

        // 2. Promedio páginas
        double promPaginas = Caso3_Libro.getPromedioPaginas(libros);
        System.out.printf("2. Promedio de páginas de todos los libros: %.2f%n", promPaginas);

        // 3. Agrupar libros por autor y mostrar en formato vertical

        Map<String, List<Libro>> librosAgrupados = libros.stream()
                .collect(Collectors.groupingBy(Libro::getAutor));

        System.out.println("3. Libros agrupados por autor:");
        librosAgrupados.forEach((autor, listaLibros) -> {
            System.out.printf("\n Autor: %s (%d libros)%n", autor, listaLibros.size());
            listaLibros.stream()
                    .map(Libro::getTitulo)
                    .forEach(titulo -> System.out.println("   • " + titulo));
            System.out.println(); // Salto de línea entre autores
        });
        // 4. Libro más caro
        Libro masCaro = Caso3_Libro.getLibroMasCaro(libros);
        System.out.println("4. Libro más caro: " + (masCaro != null ? masCaro.getTitulo() + " ($" + masCaro.getPrecio() + ")" : "N/A"));

        // --- CASO 4: EMPLEADOS ---
        System.out.println("\n=== CASO 4: EMPLEADOS ===");

        // 1. Empleados con salario > 2000, ordenados descendentemente
        List<Empleado> bienPagos = Caso4_Empleado.getEmpleadosBienPagos(empleados);
        System.out.println("1. Empleados con salario > $2000:");
        bienPagos.forEach(e -> System.out.printf("   • %s | $%.2f%n", e.getNombre(), e.getSalario()));

        // 2. Salario promedio general
        double promedioSalario = Caso4_Empleado.getSalarioPromedioGeneral(empleados);
        System.out.printf("2. Salario promedio general: $%.2f%n", promedioSalario);

        // 3. Suma de salarios por departamento
        Map<String, Double> sumaPorDepto = Caso4_Empleado.getSumaSalariosPorDepartamento(empleados);
        System.out.println("3. Suma de salarios por departamento:");
        sumaPorDepto.forEach((depto, total) ->
                System.out.printf("   • %-12s → Total: $%,.2f%n", depto, total)
        );
        // 4. Obtener los nombres de los 2 empleados más jóvenes.
        List<String> masJovenes = Caso4_Empleado.getDosEmpleadosMasJovenes(empleados);
        System.out.println("4. Los 2 empleados más jóvenes:");
        masJovenes.forEach(nombre ->
                System.out.printf("   • %s%n", nombre)
        );

    }
}