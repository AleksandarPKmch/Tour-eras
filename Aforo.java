public class Aforo {


    private int capacidad;

  
    public Aforo(int capacidad) {
        this.capacidad = capacidad;
    }

    public int getCapacidad() {
        return capacidad;
    }


    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }

    public void reducirAforo(int boletosVendidos) {
        if (boletosVendidos <= capacidad) {
            capacidad -= boletosVendidos;
        }
    }

    public boolean hayEspacio(int boletosSolicitados) {
        return capacidad >= boletosSolicitados;
    }

    public void mostrarAforo() {
        System.out.println("Boletos disponibles: " + capacidad);
    }
}
