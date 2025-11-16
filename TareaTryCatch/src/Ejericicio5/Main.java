package Ejericicio5;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Producto> lista = new ArrayList<>();

        try {
            System.out.print("Código: ");
            String codigo = sc.nextLine();

            System.out.print("Nombre: ");
            String nombre = sc.nextLine();

            System.out.print("Precio base: ");
            double precio = Double.parseDouble(sc.nextLine()); // NumberFormatException

            System.out.print("Tipo (1=Nacional, 2=Importado): ");
            int tipo = Integer.parseInt(sc.nextLine());

            Producto p;

            if (tipo == 1)
                p = new ProductoNacional(codigo, nombre, precio);
            else if (tipo == 2)
                p = new ProductoImportado(codigo, nombre, precio);
            else
                throw new IllegalArgumentException("Tipo inválido.");

            lista.add(p);
            System.out.println("Producto registrado.");

            if (lista.isEmpty()) {
                throw new DatosInvalidosException("La lista está vacía. No se puede calcular el promedio.");
            }

            System.out.println("\nProducto ingresado:");
            System.out.println("Precio final: $" + p.precioFinal());

            double suma = 0;
            for (Producto prod : lista) {
                suma += prod.precioFinal();
            }
            System.out.println("\nPromedio de precios finales: $" + (suma / lista.size()));

        } catch (NumberFormatException e) {
            System.out.println("Error: Debe ingresar números válidos.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (DatosInvalidosException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error general.");
        }
    }
}
