public class Disponibilidad {

    private int boletosDisponibles;

    public Disponibilidad(int boletosDisponibles) {
        this.boletosDisponibles = boletosDisponibles;
    }

    public int getBoletosDisponibles() {
        return boletosDisponibles;
    }

    public void setBoletosDisponibles(int boletosDisponibles) {
        this.boletosDisponibles = boletosDisponibles;
    }

    public boolean hayDisponibilidad(int cantidad) {
        return boletosDisponibles >= cantidad;
    }

    public void venderBoletos(int cantidad) {
        if (cantidad <= boletosDisponibles) {
            boletosDisponibles -= cantidad;
        } else {
            boletosDisponibles = 0;
        }
    }

    public void mostrarDisponibilidad() {
        System.out.println("Boletos disponibles: " + boletosDisponibles);
    }
}