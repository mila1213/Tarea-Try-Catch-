package Ejercicio4;

import java.util.Scanner;

public class Pago {
    private double pago1;

    public Pago(double pago1) throws PagoInvalidoException {
        validarPago(pago1);
        this.pago1 = pago1;
    }

    public static void validarPago(double pago) throws PagoInvalidoException {
        if (pago < 0) {
            throw new PagoInvalidoException("El pago no puede ser negativo.");
        }
        if (pago == 0) {
            throw new PagoInvalidoException("El pago no puede ser igual a 0.");
        }
        if (pago > 5000) {
            throw new PagoInvalidoException("El pago no puede superar los $5000.");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Ingrese el precio: ");
            double pagoIngresado = sc.nextDouble();

            Pago pago = new Pago(pagoIngresado);
            System.out.println("Pago válido: $" + pago.pago1);

        } catch (PagoInvalidoException e) {
            System.out.println("Pago inválido: " + e.getMessage());

        } catch (Exception e) {
            System.out.println("Error: debe ingresar un número.");
        }

        sc.close();
    }
}
