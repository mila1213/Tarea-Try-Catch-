package Ejercicio1;
import java.util.Scanner;
public class Producto {
    private double precio;
    private String nombre;

    public Producto(double precio, String nombre) {
        this.precio = precio;
        this.nombre = nombre;
    }
    public void mostrarInfo() {
        System.out.println("Producto: " + nombre + " | Precio: " + precio);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Ingrese el valor del producto: ");
            double precio = Double.parseDouble(sc.nextLine());
            if (precio < 0) {
                System.out.println("Error: El precio no puede ser negativo.");
                return;
            }
            System.out.print("Ingrese el nombre del producto: ");
            String nombre = sc.nextLine();
            Producto p = new Producto(precio, nombre);
            double precioFinal = precio * 1.15;
            System.out.println("El precio con IVA es: " + precioFinal);
            p.mostrarInfo();
        } catch (NumberFormatException e) {
            System.out.println("Error: Debe ingresar un número válido para el precio.");
        }
    }
}
