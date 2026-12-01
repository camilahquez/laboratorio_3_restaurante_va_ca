package org.example.controlador;

import org.example.entidades.Categoria;
import org.example.entidades.Producto;
import org.example.servicios.CategoriaServicio;
import org.example.servicios.ProductoServicio;
import java.util.Scanner;

public class ProductoControlador {
    private final ProductoServicio servicio = new ProductoServicio();
    private final CategoriaServicio categoriaServicio = new CategoriaServicio();
    private final Scanner sc;

    public ProductoControlador(Scanner sc) {
        this.sc = sc;
    }

    public void menu() {
        int op;
        do {
            System.out.println("\n--- PRODUCTOS ---");
            System.out.println("1. Crear");
            System.out.println("2. Listar");
            System.out.println("3. Buscar por nombre");
            System.out.println("4. Consultar");
            System.out.println("5. Editar");
            System.out.println("6. Cambiar disponibilidad");
            System.out.println("7. Eliminar");
            System.out.println("0. Volver");
            System.out.print("Opción: ");
            op = leerEntero();
            try {
                switch (op) {
                    case 1 -> crear();
                    case 2 -> servicio.listar().forEach(System.out::println);
                    case 3 -> buscar();
                    case 4 -> consultar();
                    case 5 -> editar();
                    case 6 -> cambiarDisponibilidad();
                    case 7 -> eliminar();
                    case 0 -> { }
                    default -> System.out.println("Opción no válida.");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Error de base de datos: " + e.getMessage());
            }
        } while (op != 0);
    }

    private void crear() throws Exception {
        System.out.print("Código: ");
        String codigo = sc.nextLine().trim();
        System.out.print("Nombre: ");
        String nombre = sc.nextLine().trim();
        System.out.print("Descripción: ");
        String descripcion = sc.nextLine().trim();
        Categoria categoria = elegirCategoria();
        double precio = leerPrecio("Precio: ");
        servicio.crear(new Producto(codigo, nombre, descripcion, categoria, precio, true));
        System.out.println("Producto creado correctamente.");
    }

    private void buscar() throws Exception {
        System.out.print("Nombre a buscar: ");
        var resultados = servicio.buscar(sc.nextLine().trim());
        if (resultados.isEmpty()) {
            System.out.println("No se encontraron productos.");
        } else {
            resultados.forEach(System.out::println);
        }
    }

    private void consultar() throws Exception {
        System.out.print("Código: ");
        Producto p = servicio.consultar(sc.nextLine().trim());
        System.out.println(p);
        System.out.println("Descripción: " + p.getDescripcion());
    }

    private void editar() throws Exception {
        System.out.print("Código del producto a editar: ");
        Producto p = servicio.consultar(sc.nextLine().trim());
        System.out.print("Nuevo nombre (" + p.getNombre() + "): ");
        String nombre = sc.nextLine().trim();
        System.out.print("Nueva descripción (" + p.getDescripcion() + "): ");
        String descripcion = sc.nextLine().trim();
        if (!nombre.isEmpty()) p.setNombre(nombre);
        if (!descripcion.isEmpty()) p.setDescripcion(descripcion);

        System.out.print("¿Cambiar categoría? (s/n): ");
        if (sc.nextLine().trim().equalsIgnoreCase("s")) {
            p.setCategoria(elegirCategoria());
        }
        System.out.print("¿Cambiar precio? (s/n): ");
        if (sc.nextLine().trim().equalsIgnoreCase("s")) {
            p.setPrecio(leerPrecio("Nuevo precio: "));
        }
        servicio.editar(p);
        System.out.println("Producto actualizado correctamente.");
    }

    private void cambiarDisponibilidad() throws Exception {
        System.out.print("Código: ");
        String codigo = sc.nextLine().trim();
        Producto p = servicio.consultar(codigo);
        servicio.cambiarDisponibilidad(codigo, !p.isDisponible());
        System.out.println("Producto marcado como " + (p.isDisponible() ? "no disponible." : "disponible."));
    }

    private void eliminar() throws Exception {
        System.out.print("Código: ");
        String codigo = sc.nextLine().trim();
        System.out.print("¿Seguro que desea eliminarlo? (s/n): ");
        if (sc.nextLine().trim().equalsIgnoreCase("s")) {
            servicio.eliminar(codigo);
            System.out.println("Producto eliminado correctamente.");
        } else {
            System.out.println("Operación cancelada.");
        }
    }

    private Categoria elegirCategoria() throws Exception {
        System.out.println("Categorías disponibles:");
        categoriaServicio.listar().forEach(System.out::println);
        System.out.print("Código de la categoría: ");
        return new Categoria(sc.nextLine().trim(), null, null, true);
    }

    private double leerPrecio(String mensaje) {
        System.out.print(mensaje);
        try {
            return Double.parseDouble(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("El precio debe ser un número.");
        }
    }

    private int leerEntero() {
        try {
            return Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}