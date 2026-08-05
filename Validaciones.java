public class Validaciones {

    public boolean ticketValido(int ticket, int a, int b) {

        int menor = Math.min(a, b);
        int mayor = Math.max(a, b);

        return ticket >= menor && ticket <= mayor;
    }

    public boolean validarEspacio(Localidades localidad) {

        return localidad.getDisponibles() > 0;
    }

    public int validarDisponibilidad(Localidades localidad, int boletosSolicitados) {

        if (localidad.getDisponibles() >= boletosSolicitados) {
            return boletosSolicitados;
        } else {
            return localidad.getDisponibles();
        }
    }


    public boolean validarPrecio(Localidades localidad, double presupuesto, int boletos) {

        double total = localidad.getPrecio() * boletos;

        return presupuesto >= total;
    }

}