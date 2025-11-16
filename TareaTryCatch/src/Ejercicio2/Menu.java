package Ejercicio2;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Menu {
    public String cargo;
    public String nombre;
    public double sueldo;

    public Menu(){
        cargo = "Gerente";
        nombre = "Maria Lopez";
        sueldo = 850.25;
    }
    public void mostrarNombre(){
        System.out.println("Nombre: " + nombre);
    }
    public void mostrarSueldo(){
        System.out.println("Sueldo: " + sueldo);
    }

    public void mostrarRol(){
        System.out.println("Cargo: " + cargo);
    }
    // MAIN
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Menu empleado = new Menu();
        int opcion;

        do {
            System.out.println("\n--- MENÚ ---");
            System.out.println("1. Mostrar nombre");
            System.out.println("2. Mostrar sueldo");
            System.out.println("3. Mostrar cargo");
            System.out.println("4. Salir");
            System.out.print("Introduce el número de opción: ");

            try {
                opcion = sc.nextInt();

                switch (opcion) {
                    case 1:
                        empleado.mostrarNombre();
                        break;
                    case 2:
                        empleado.mostrarSueldo();
                        break;
                    case 3:
                        empleado.mostrarRol();
                        break;
                    case 4:
                        System.out.println("Saliendo del programa");
                        break;
                    default:
                        System.out.println("Opción incorrecta");
                }
            } catch (InputMismatchException e) {
                System.out.println("Error: debes ingresar un número.");
                sc.nextLine();
                opcion = -1;
            }
        } while (opcion != 4);
    }
}
