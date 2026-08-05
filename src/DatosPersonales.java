    public class DatosPersonales {

    private String nombre;
    private String correo;
    private int cantidadBoletos;
    private double presupuesto;

    public DatosPersonales(String nombre, String correo, int cantidadBoletos, double presupuesto) {
        this.nombre = nombre;
        this.correo = correo;
        this.cantidadBoletos = cantidadBoletos;
        this.presupuesto = presupuesto;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public int getCantidadBoletos() {
        return cantidadBoletos;
    }

    public double getPresupuesto() {
        return presupuesto;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public void setCantidadBoletos(int cantidadBoletos) {
        this.cantidadBoletos = cantidadBoletos;
    }

    public void setPresupuesto(double presupuesto) {
        this.presupuesto = presupuesto;
    }

    public void mostrarDatos() {
        System.out.println("Datos del comprador");
        System.out.println("Nombre: " + nombre);
        System.out.println("Correo: " + correo);
        System.out.println("Boletos solicitados: " + cantidadBoletos);
        System.out.println("Presupuesto: $" + presupuesto);
    }
}

