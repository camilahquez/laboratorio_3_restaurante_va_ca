package org.example.controlador;

import org.example.entidades.Categoria;
import org.example.servicios.CategoriaServicio;
import java.util.Scanner;

public class CategoriaControlador {
    private final CategoriaServicio servicio = new CategoriaServicio();
    private final Scanner sc;

    public CategoriaControlador(Scanner sc) {
        this.sc = sc;
    }

    public void menu() {
        int op;
        do {
            System.out.println("\n--- CATEGORÍAS ---");
            System.out.println("1. Crear");
            System.out.println("2. Listar");
            System.out.println("3. Consultar");
            System.out.println("4. Editar");
            System.out.println("5. Activar/Desactivar");
            System.out.println("6. Eliminar");
            System.out.println("0. Volver");
            System.out.print("Opción: ");
            op = leerEntero();
            try {
                switch (op) {
                    case 1 -> crear();
                    case 2 -> servicio.listar().forEach(System.out::println);
                    case 3 -> consultar();
                    case 4 -> editar();
                    case 5 -> cambiarEstado();
                    case 6 -> eliminar();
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
        servicio.crear(new Categoria(codigo, nombre, descripcion, true));
        System.out.println("Categoría creada correctamente.");
    }

    private void consultar() throws Exception {
        System.out.print("Código: ");
        System.out.println(servicio.consultar(sc.nextLine().trim()));
    }

    private void editar() throws Exception {
        System.out.print("Código de la categoría a editar: ");
        Categoria c = servicio.consultar(sc.nextLine().trim());
        System.out.print("Nuevo nombre (" + c.getNombre() + "): ");
        String nombre = sc.nextLine().trim();
        System.out.print("Nueva descripción (" + c.getDescripcion() + "): ");
        String descripcion = sc.nextLine().trim();
        if (!nombre.isEmpty()) c.setNombre(nombre);
        if (!descripcion.isEmpty()) c.setDescripcion(descripcion);
        servicio.editar(c);
        System.out.println("Categoría actualizada correctamente.");
    }

    private void cambiarEstado() throws Exception {
        System.out.print("Código: ");
        String codigo = sc.nextLine().trim();
        Categoria c = servicio.consultar(codigo);
        servicio.cambiarEstado(codigo, !c.isEstado());
        System.out.println("Categoría " + (c.isEstado() ? "desactivada." : "activada."));
    }

    private void eliminar() throws Exception {
        System.out.print("Código: ");
        String codigo = sc.nextLine().trim();
        System.out.print("¿Seguro que desea eliminarla? (s/n): ");
        if (sc.nextLine().trim().equalsIgnoreCase("s")) {
            servicio.eliminar(codigo);
            System.out.println("Categoría eliminada correctamente.");
        } else {
            System.out.println("Operación cancelada.");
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