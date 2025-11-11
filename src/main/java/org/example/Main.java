package org.example;

import org.example.entities.CP1.Alumno;
import org.example.entities.CP1.Curso;
import org.example.entities.CP2.Producto;
import org.example.entities.CP2.Categoria;
import org.example.entities.CP3.Libro;
import org.example.entities.CP4.Departamento;
import org.example.entities.CP4.Empleado;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.stream.Collectors;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        casoPractico1();
        casoPractico2();
        casoPractico3();
        casoPractico4();

    }

    public static void casoPractico1() {
        // Caso Práctico 1 - Alumnos
        // Crear cursos
        Curso cursoJava = Curso.builder()
                .id(1L)
                .nombre("Java Avanzado")
                .descripcion("Curso de Java avanzado")
                .build();

        Curso cursoPython = Curso.builder()
                .id(2L)
                .nombre("Python Básico")
                .descripcion("Conocimientos básicos de Python")
                .build();

        // Crear lista de 5 alumnos usando builder
        List<Alumno> alumnos = Arrays.asList(
                Alumno.builder()
                        .nombre("Juan")
                        .apellido("García")
                        .curso(cursoJava)
                        .nota(8.5f)
                        .build(),
                Alumno.builder()
                        .nombre("María")
                        .apellido("López")
                        .curso(cursoJava)
                        .nota(9.2f)
                        .build(),
                Alumno.builder()
                        .nombre("Carlos")
                        .apellido("Martínez")
                        .curso(cursoPython)
                        .nota(5.2f)
                        .build(),
                Alumno.builder()
                        .nombre("Ana")
                        .apellido("Rodríguez")
                        .curso(cursoPython)
                        .nota(6.8f)
                        .build(),
                Alumno.builder()
                        .nombre("Pedro")
                        .apellido("Sánchez")
                        .curso(cursoJava)
                        .nota(4.5f)
                        .build()
        );
        System.out.println("Lista de alumnos:");
        alumnos.forEach(System.out::println);
        System.out.println("--------------------------------");

        // 1. Mostrar alumnos con nota mayor a 7 ordenados por nota ascendente
        System.out.println("Alumnos con nota mayor a 7 ordenados por nota ascendente:");
        alumnos.stream().filter(
                a -> a.getNota() > 7
        ).sorted(
                (a1, a2) -> a1.getNota().compareTo(a2.getNota())
        ).forEach(
                a -> System.out.println(a.getNombre().toUpperCase() + ": " + a.getNota())
        );

        // 2. Calculo de promedio general de notas
        Double accum = alumnos.stream()
                .reduce(
                        0.0,
                        (acum, a) -> acum + a.getNota(),
                        Double::sum
                );
        Double promedio = accum / alumnos.size();
        System.out.println("Promedio general de notas: " + promedio);

        //3. Agrupar alumnos por curso
        Map<Curso, List<Alumno>> porCurso = alumnos.stream()
                .collect(
                        Collectors.groupingBy(Alumno::getCurso)
                );
        System.out.println("Alumnos agrupados por curso: " + porCurso);

        //4. Top 3 Alumnos con mejores notas
        List top3Alumno = alumnos.stream().sorted(
                (a1, a2) -> a2.getNota().compareTo(a1.getNota())
        ).limit(3).toList();
        System.out.println("Top 3 Alumnos con mejores notas: " + top3Alumno);
    }
    public static void casoPractico2() {
        // Caso Práctico 2 - Producto
        // Crear lista de 20 productos distribuidos en 3 categorías
        List<Producto> productos = Arrays.asList(
                // Categoría ELECTRÓNICA (7 productos)
                Producto.builder()
                        .nombre("Laptop")
                        .precio(899.99)
                        .categoria(Categoria.ELECTRONICA)
                        .stock(5)
                        .build(),
                Producto.builder()
                        .nombre("Mouse")
                        .precio(29.99)
                        .categoria(Categoria.ELECTRONICA)
                        .stock(50)
                        .build(),
                Producto.builder()
                        .nombre("Teclado")
                        .precio(119.99)
                        .categoria(Categoria.ELECTRONICA)
                        .stock(30)
                        .build(),
                Producto.builder()
                        .nombre("Monitor")
                        .precio(299.99)
                        .categoria(Categoria.ELECTRONICA)
                        .stock(10)
                        .build(),
                Producto.builder()
                        .nombre("Auriculares")
                        .precio(149.99)
                        .categoria(Categoria.ELECTRONICA)
                        .stock(25)
                        .build(),
                Producto.builder()
                        .nombre("Webcam")
                        .precio(89.99)
                        .categoria(Categoria.ELECTRONICA)
                        .stock(15)
                        .build(),
                Producto.builder()
                        .nombre("Hub USB")
                        .precio(39.99)
                        .categoria(Categoria.ELECTRONICA)
                        .stock(40)
                        .build(),

                // Categoría ROPA (7 productos)
                Producto.builder()
                        .nombre("Camiseta")
                        .precio(29.99)
                        .categoria(Categoria.ROPA)
                        .stock(60)
                        .build(),
                Producto.builder()
                        .nombre("Pantalón")
                        .precio(59.99)
                        .categoria(Categoria.ROPA)
                        .stock(40)
                        .build(),
                Producto.builder()
                        .nombre("Chaqueta")
                        .precio(129.99)
                        .categoria(Categoria.ROPA)
                        .stock(20)
                        .build(),
                Producto.builder()
                        .nombre("Zapatos")
                        .precio(119.99)
                        .categoria(Categoria.ROPA)
                        .stock(35)
                        .build(),
                Producto.builder()
                        .nombre("Calcetines")
                        .precio(9.99)
                        .categoria(Categoria.ROPA)
                        .stock(100)
                        .build(),
                Producto.builder()
                        .nombre("Gorra")
                        .precio(24.99)
                        .categoria(Categoria.ROPA)
                        .stock(50)
                        .build(),
                Producto.builder()
                        .nombre("Bufanda")
                        .precio(34.99)
                        .categoria(Categoria.ROPA)
                        .stock(45)
                        .build(),

                // Categoría HOGAR (6 productos)
                Producto.builder()
                        .nombre("Lámpara LED")
                        .precio(109.99)
                        .categoria(Categoria.HOGAR)
                        .stock(30)
                        .build(),
                Producto.builder()
                        .nombre("Almohada")
                        .precio(39.99)
                        .categoria(Categoria.HOGAR)
                        .stock(50)
                        .build(),
                Producto.builder()
                        .nombre("Sábanas")
                        .precio(79.99)
                        .categoria(Categoria.HOGAR)
                        .stock(25)
                        .build(),
                Producto.builder()
                        .nombre("Toalla")
                        .precio(19.99)
                        .categoria(Categoria.HOGAR)
                        .stock(80)
                        .build(),
                Producto.builder()
                        .nombre("Espejo")
                        .precio(139.99)
                        .categoria(Categoria.HOGAR)
                        .stock(20)
                        .build(),
                Producto.builder()
                        .nombre("Reloj de pared")
                        .precio(49.99)
                        .categoria(Categoria.HOGAR)
                        .stock(35)
                        .build()
        );
        System.out.println("Lista de productos:");
        productos.forEach(System.out::println);
        System.out.println("--------------------------------");

        // 1. Mostrar productos con precio mayor a 100 ordenados de forma descendente
        System.out.println("Productos con precio mayor a 100 ordenados de forma descendente:");
        productos.stream().filter(
                p -> p.getPrecio() > 100
        ).sorted(
                (p1,p2) -> p2.getPrecio().compareTo(p1.getPrecio())
        ).forEach(System.out::println);

        // 2. Agrupar productos por categoria y calcular stoc total
        Map<Categoria,List<Producto>> porCategoria = productos.stream()
                .collect(
                        Collectors.groupingBy(Producto::getCategoria)
                );
        Double promedio = productos.stream().mapToDouble(Producto::getPrecio).average().getAsDouble();
        System.out.println("Productos agrupados por categoría:");
        System.out.println(porCategoria);
        System.out.println("Promedio de precios: " + promedio);

        // 3. Encadenado de string
        String productosStr = productos.stream()
                .map(p -> "Producto:"+p.getNombre()+" Precio:$"+p.getPrecio())
                .collect(Collectors.joining(";"));
        System.out.println("Productos como String:");
        System.out.println(productosStr);

        // 4. Precio promedio general y por categoria
        Map<Categoria, Double> promedioPorCategoria = productos.stream()
                .collect(
                        Collectors.groupingBy(
                                Producto::getCategoria,
                                Collectors.averagingDouble(Producto::getPrecio)
                        )
                );
        System.out.println("Promedio por categoría: " + promedioPorCategoria);
    }
    public static void casoPractico3(){
        // Carga de datos iniciales
        List<Libro> libros = new ArrayList<>();
        Random random = new Random();
        String[] titulos = {"El señor de los anillos", "Fundación", "Dune", "Cien años de soledad", "Crónica de una muerte anunciada", "El túnel", "La metamorfosis", "1984", "El gran Gatsby", "Moby Dick", "Harry Potter", "El código Da Vinci", "El principito", "Don Quijote", "La Odisea", "Hamlet", "Romeo y Julieta", "Orgullo y prejuicio", "Crimen y castigo", "Guerra y paz"};
        String[] autores = {"J.R.R. Tolkien", "Isaac Asimov", "Frank Herbert", "Gabriel García Márquez", "Gabriel García Márquez", "Ernesto Sabato", "Franz Kafka", "George Orwell", "F. Scott Fitzgerald", "Herman Melville", "J.K. Rowling", "Dan Brown", "Antoine de Saint-Exupéry", "Miguel de Cervantes", "Homero", "William Shakespeare", "William Shakespeare", "Jane Austen", "Fiódor Dostoyevski", "León Tolstói"};

        for (int i = 0; i < 10; i++) {
            libros.add(Libro.builder()
                    .titulo(titulos[i])
                    .autor(autores[i])
                    .paginas(random.nextInt(290) + 10)
                    .precio(Math.round((random.nextDouble() * 50 + 10) * 100.0) / 100.0)
                    .build());
        }

        for (int i = 10; i < 20; i++) {
            libros.add(Libro.builder()
                    .titulo(titulos[i])
                    .autor(autores[i])
                    .paginas(random.nextInt(400) + 301)
                    .precio(Math.round((random.nextDouble() * 50 + 10) * 100.0) / 100.0)
                    .build());
        }

        libros.stream().forEach(System.out::println);

        System.out.println("--------------------------------");

        // 1. Listar titulos de libros con más de 300 páginas, ordenados alfabéticamente.
        System.out.println("Libros con más de 300 páginas:");
        List<String> titulosConMasde300p = libros.stream()
                .filter(l -> l.getPaginas() > 300)
                .sorted((l1, l2) -> l1.getTitulo().compareTo(l2.getTitulo()))
                .map(Libro::getTitulo)
                .toList();
        System.out.println(titulosConMasde300p);

        // 2. Calcular el precio promedio de todos los libros.
        Double promedioPrecio = libros.stream()
                .mapToDouble(Libro::getPrecio)
                .average().getAsDouble();

        System.out.println("Precio promedio de libros: " + promedioPrecio);

        // 3. Agrupar por autor y contar cuantos tiene cada uno
        Map<String, Long> LibrosPorAutor = libros.stream()
                .collect(
                        Collectors.groupingBy(
                                Libro::getAutor,
                                Collectors.counting()
                        )
                );
        System.out.println("Libros por autor: " + LibrosPorAutor);

        // 4. Libro más caro
        Libro libroMasCaro = libros.stream()
                .max((l1, l2) -> l1.getPrecio().compareTo(l2.getPrecio()))
                .get();
        System.out.println("Libro más caro: " + libroMasCaro);
    }
    public static void casoPractico4(){
        // Caso Práctico 4 - Empleados
        // Crear departamentos
        List<Departamento> departamentos = Arrays.asList(
            Departamento.builder()
                .nombre("Recursos Humanos")
                .descripcion("Gestión de personal")
                .ubicacion("Piso 2")
                .telefono("456-7890")
                .email("hr@company.com")
                .build(),
            Departamento.builder()
                .nombre("Tecnología")
                .descripcion("Desarrollo de software")
                .ubicacion("Piso 3")
                .telefono("456-7891")
                .email("tech@company.com")
                .build(),
            Departamento.builder()
                .nombre("Ventas")
                .descripcion("Ventas y marketing")
                .ubicacion("Piso 1")
                .telefono("456-7892")
                .email("sales@company.com")
                .build()
        );

        // Crear lista de empleados
        List<Empleado> empleados = Arrays.asList(
            Empleado.builder()
                .nombre("Ana")
                .apellido("García")
                .departamento(departamentos.get(0))
                .salario(500.0)
                .edad(28)
                .build(),
            Empleado.builder()
                .nombre("Carlos")
                .apellido("López")
                .departamento(departamentos.get(1))
                .salario(1000.0)
                .edad(32)
                .build(),
            Empleado.builder()
                .nombre("María")
                .apellido("Martínez")
                .departamento(departamentos.get(2))
                .salario(1500.0)
                .edad(29)
                .build(),
            Empleado.builder()
                .nombre("Pedro")
                .apellido("Rodríguez")
                .departamento(departamentos.get(0))
                .salario(2000.0)
                .edad(26)
                .build(),
            Empleado.builder()
                .nombre("Laura")
                .apellido("Sánchez")
                .departamento(departamentos.get(1))
                .salario(2500.0)
                .edad(35)
                .build(),
            Empleado.builder()
                .nombre("José")
                .apellido("Fernández")
                .departamento(departamentos.get(2))
                .salario(3000.0)
                .edad(31)
                .build(),
            Empleado.builder()
                .nombre("Isabel")
                .apellido("Gómez")
                .departamento(departamentos.get(0))
                .salario(800.0)
                .edad(27)
                .build(),
            Empleado.builder()
                .nombre("Miguel")
                .apellido("Pérez")
                .departamento(departamentos.get(1))
                .salario(1200.0)
                .edad(33)
                .build(),
            Empleado.builder()
                .nombre("Carmen")
                .apellido("Ruiz")
                .departamento(departamentos.get(2))
                .salario(1800.0)
                .edad(30)
                .build(),
            Empleado.builder()
                .nombre("Antonio")
                .apellido("Díaz")
                .departamento(departamentos.get(0))
                .salario(2200.0)
                .edad(25)
                .build()
        );

        System.out.println("Lista de empleados:");
        empleados.stream().forEach(System.out::println);

        System.out.println("--------------------------------");

        // 1. Mostrar empleados con salario mayor a 2000 en orden descendente
        System.out.println("Empleados con salario mayor a 2000 en orden descendente:");
        empleados.stream()
                .filter(e -> e.getSalario() > 2000)
                .sorted((e1, e2) -> e2.getSalario().compareTo(e1.getSalario()))
                .forEach(System.out::println);
        // 2. Calcular salario promedio total
        Double salarioPromedio = empleados.stream()
                .mapToDouble(Empleado::getSalario)
                .average().getAsDouble();
        System.out.println("Salario promedio total: " + salarioPromedio);
        // 3. Agrupar empleados por departamento
        Map<Departamento, Double> salarioPorDepartamento = empleados.stream()
                .collect(
                        Collectors.groupingBy(
                                Empleado::getDepartamento,
                                Collectors.averagingDouble(Empleado::getSalario)
                        )
                );
        System.out.println("Salario promedio por departamento: " + salarioPorDepartamento);
        // 4. 2 empleados más jóvenes
        List<Empleado> empleadosMasJovenes = empleados.stream()
                .sorted((e1, e2) -> e1.getEdad().compareTo(e2.getEdad()))
                .limit(2)
                .toList();
        System.out.println("2 empleados más jóvenes: " + empleadosMasJovenes);
    }
}