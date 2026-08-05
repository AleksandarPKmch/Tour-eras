import java.util.Random;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        Localidades loc1 = new Localidades("Localidad 1", 100, 20);
        Localidades loc5 = new Localidades("Localidad 5", 500, 20);
        Localidades loc10 = new Localidades("Localidad 10", 1000, 20);

        DatosPersonales comprador = null;
        Validaciones validar = new Validaciones();

        int opcion;

        do {

            System.out.println("Menus");
            System.out.println("1. Nuevo comprador");
            System.out.println("2. Nueva solicitud de boletos");
            System.out.println("3. Consultar disponibilidad total");
            System.out.println("4. Consultar disponibilidad individual");
            System.out.println("5. Reporte de caja");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opcion: ");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1:

                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();

                    System.out.print("Correo: ");
                    String correo = sc.nextLine();

                    System.out.print("Cantidad de boletos: ");
                    int cantidad = sc.nextInt();

                    System.out.print("Presupuesto: ");
                    double presupuesto = sc.nextDouble();

                    comprador = new DatosPersonales(nombre, correo, cantidad, presupuesto);

                    System.out.println("Comprador registrado.");

                    break;

                case 2:

                    if (comprador == null) {
                        System.out.println("Debe registrar un comprador primero");
                        break;
                    }

                    Ticket boleto = new Ticket();
                    int ticket = boleto.getTicket();

                    boleto.mostrarTicket();
                    int a = random.nextInt(15000) + 1;
                    int b = random.nextInt(15000) + 1;

                    System.out.println("Ticket generado: " + ticket);
                    System.out.println("Rango: " + Math.min(a, b) + " - " + Math.max(a, b));

                    if (!validar.ticketValido(ticket, a, b)) {
                        System.out.println("Su ticket no fue seleccionado");
                        break;
                    }

                    System.out.println("Ticket list para la comrpa");

                    int localidadAleatoria = random.nextInt(3);

                    Localidades localidad;

                    switch (localidadAleatoria) {

                        case 0:
                            localidad = loc1;
                            break;

                        case 1:
                            localidad = loc5;
                            break;

                        default:
                            localidad = loc10;
                    }

                    System.out.println("Localidad designada: " + localidad.getNombre());

                    if (!validar.validarEspacio(localidad)) {
                        System.out.println("La localidad esta llena sorry bro");
                        break;
                    }

                    int boletos = validar.validarDisponibilidad(localidad, comprador.getCantidadBoletos());

                    if (boletos == 0) {
                        System.out.println("No hay boletos disponibles.");
                        break;
                    }

                    if (!validar.validarPrecio(localidad, comprador.getPresupuesto(), boletos)) {
                        System.out.println("Tas pobre no te alcanza el presupuesto");
                        break;
                    }

                    localidad.venderBoletos(boletos);

                    double total = boletos * localidad.getPrecio();

                    System.out.println("Compra exitosa");
                    System.out.println("Cliente: " + comprador.getNombre());
                    System.out.println("Localidad: " + localidad.getNombre());
                    System.out.println("Boletos: " + boletos);
                    System.out.println("Total pagado: Q" + total);

                    break;

                case 3:

                    System.out.println("Total disponibles:");
                    System.out.println(loc1.getNombre() + ": Vendidos " +
                            loc1.getVendidos() +
                            "  Disponibles " +
                            loc1.getDisponibles());

                    System.out.println(loc5.getNombre() + ": Vendidos " +
                            loc5.getVendidos() +
                            "  Disponibles " +
                            loc5.getDisponibles());

                    System.out.println(loc10.getNombre() + ": Vendidos " +
                            loc10.getVendidos() +
                            "  Disponibles " +
                            loc10.getDisponibles());

                    break;

                case 4:

                    System.out.println("Seleccione localidad:");
                    System.out.println("1. Localidad 1");
                    System.out.println("2. Localidad 5");
                    System.out.println("3. Localidad 10");

                    int op = sc.nextInt();

                    switch (op) {

                        case 1:
                            System.out.println("Disponibles: " + loc1.getDisponibles());
                            break;

                        case 2:
                            System.out.println("Disponibles: " + loc5.getDisponibles());
                            break;

                        case 3:
                            System.out.println("Disponibles: " + loc10.getDisponibles());
                            break;

                        default:
                            System.out.println("Opcion invalida.");

                    }

                    break;

                case 5:

                    double caja =
                            (loc1.getVendidos() * loc1.getPrecio()) +
                            (loc5.getVendidos() * loc5.getPrecio()) +
                            (loc10.getVendidos() * loc10.getPrecio());

                    System.out.println("Total generado: Q" + caja);

                    break;

                case 6:

                    System.out.println("Programa finalizado.");

                    break;

                default:

                    System.out.println("Opcion invalida.");

            }

        } while (opcion != 6);

        sc.close();

    }
}
