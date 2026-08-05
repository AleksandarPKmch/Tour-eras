public class Localidades {

    private String nombre;
    private int precio;
    private int capacidad;
    private int vendidos;

  
    public Localidades(String nombre, int precio, int capacidad) {
        this.nombre = nombre;
        this.precio = precio;
        this.capacidad = capacidad;
        this.vendidos = 0;
    }

    public String getNombre() {
        return nombre;
    }

    public int getPrecio() {
        return precio;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public int getVendidos() {
        return vendidos;
    }

    public void setPrecio(int precio) {
        this.precio = precio;
    }

    public int getDisponibles() {
        return capacidad - vendidos;
    }

    public void venderBoletos(int cantidad) {

        if (cantidad <= getDisponibles()) {
            vendidos += cantidad;
        } else {
            vendidos = capacidad;
        }

    }
    public void mostrarInformacion() {

        System.out.println(" " + nombre + " ");
        System.out.println("Precio por boleto: $" + precio);
        System.out.println("Capacidad total: " + capacidad);
        System.out.println("Boletos vendidos: " + vendidos);
        System.out.println("Boletos disponibles: " + getDisponibles());

    }

}