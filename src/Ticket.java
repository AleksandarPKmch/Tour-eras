import java.util.Random;

public class Ticket {

    private int ticket;

    public Ticket() {
        Random random = new Random();
        ticket = random.nextInt(15000) + 1;
    }

    public int getTicket() {
        return ticket;
    }

    public void mostrarTicket() {
        System.out.println("Su numero de su boleto es: " + ticket);
    }

    public static void main(String[] args) {
        Ticket t = new Ticket();
        t.mostrarTicket();
    }
}