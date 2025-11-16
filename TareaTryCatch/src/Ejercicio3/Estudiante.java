package Ejercicio3;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Estudiante {
    public String nombre;
    public int edad;
    public Estudiante(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }
    public static boolean esNumero(String texto) {
        try {
            Integer.parseInt(texto);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.println("Ingrese el nombre del estudiante:");
            String nombre = sc.nextLine();
            System.out.println("Ingrese la edad del estudiante:");
            int edad = sc.nextInt();
            boolean datosCorrectos = true;
            // VALIDAR NOMBRE
            if (nombre == null || nombre.trim().isEmpty()) {
                System.out.println("Error: el nombre no puede estar vacío.");
                datosCorrectos = false;
            } else if (esNumero(nombre)) {
                System.out.println("Error: el nombre no puede ser un número.");
                datosCorrectos = false;
            }
            // VALIDAR EDAD
            if (edad < 0 || edad > 120) {
                System.out.println("Error: la edad debe estar entre 0 y 120.");
                datosCorrectos = false;
            }
            if (datosCorrectos) {
                Estudiante e = new Estudiante(nombre, edad);
                System.out.println("Datos correctos: " + e.nombre + ", " + e.edad);
            } else {
                System.out.println("Datos inválidos.");
            }
        } catch (InputMismatchException e) {
            System.out.println("Error: la edad debe ser un número.");
        }
    }
}
