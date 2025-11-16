package Ejericicio5;

public abstract class Producto {

    protected String codigo;
    protected String nombre;
    protected double precioBase;

    public Producto(String codigo, String nombre, double precioBase) {
        if (codigo.isEmpty() || nombre.isEmpty())
            throw new IllegalArgumentException("Los campos no pueden estar vacíos.");

        if (precioBase < 0)
            throw new IllegalArgumentException("El precio base no puede ser negativo.");

        this.codigo = codigo;
        this.nombre = nombre;
        this.precioBase = precioBase;
    }

    public abstract double precioFinal();
}
