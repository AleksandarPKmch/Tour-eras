public class Presupuesto {

    private double presupuesto;

    public Presupuesto(double presupuesto) {
        this.presupuesto = presupuesto;
    }

    public double getPresupuesto() {
        return presupuesto;
    }

    public void setPresupuesto(double presupuesto) {
        this.presupuesto = presupuesto;
    }

    public boolean alcanzaPresupuesto(double totalCompra) {
        return presupuesto >= totalCompra;
    }


    public void descontar(double totalCompra) {
        if (totalCompra <= presupuesto) {
            presupuesto -= totalCompra;
        }
    }

    public void mostrarPresupuesto() {
        System.out.println("Presupuesto disponible: Q" + presupuesto);
    }
}