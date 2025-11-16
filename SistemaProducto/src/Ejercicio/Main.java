package Ejercicio;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Producto> lista = new ArrayList<>();
        int opcion = 0;

        do {
            System.out.println("\n--- SISTEMA DE PRODUCTOS ---");
            System.out.println("1. Registrar producto");
            System.out.println("2. Mostrar productos");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opción: ");

            try {
                String linea = sc.nextLine();
                if (linea.trim().isEmpty()) {
                    System.out.println("Ingrese una opción válida.");
                    continue;
                }
                opcion = Integer.parseInt(linea);

                switch (opcion) {
                    case 1:
                        System.out.print("Ingrese nombre del producto: ");
                        String nombre = sc.nextLine();

                        System.out.print("Ingrese precio del producto: ");
                        String precioStr = sc.nextLine();
                        double precio = Double.parseDouble(precioStr);

                        Producto p = new Producto(nombre, precio);
                        lista.add(p);
                        System.out.println("Producto registrado correctamente.");
                        break;

                    case 2:
                        if (lista.isEmpty()) {
                            System.out.println("No hay productos registrados.");
                        } else {
                            System.out.println("\n--- LISTA DE PRODUCTOS ---");
                            for (Producto prod : lista) {
                                System.out.println(prod);
                            }
                        }
                        break;

                    case 3:
                        System.out.println("Saliendo del sistema...");
                        break;

                    default:
                        System.out.println("Opción no válida.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Error: Debe ingresar un número válido.");
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Error inesperado: " + e.getMessage());
            }

        } while (opcion != 3);

        sc.close();
    }
}
