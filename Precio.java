public class Precio {

    private int precio;
    public Precio(int precio) {
        this.precio = precio;
    }

    public int getPrecio() {
        return precio;
    }


    public void setPrecio(int precio) {
        this.precio = precio;
    }

    public int calcularTotal(int cantidadBoletos) {
        return precio * cantidadBoletos;
    }

    public boolean presupuestoSuficiente(double presupuesto, int cantidadBoletos) {
        return presupuesto >= calcularTotal(cantidadBoletos);
    }

    public void mostrarPrecio() {
        System.out.println("Precio por boleto: Q" + precio);
    }
}