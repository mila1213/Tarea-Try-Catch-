package Ejericicio5;

public class ProductoImportado extends Producto {

    public ProductoImportado(String codigo, String nombre, double precioBase) {
        super(codigo, nombre, precioBase);
    }

    @Override
    public double precioFinal() {
        return precioBase * 1.05;
    }
}

