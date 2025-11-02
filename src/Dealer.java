package src;


public class Dealer {
    private Baraja baraja;

    public Dealer(Baraja baraja){
        this.baraja = baraja;
    }

    // Barajar las cartas
    public void barajar() {
        baraja.barajar(); 
        System.out.println("¡Baraja mezclada!");
    }
    
    // Repartir una carta
    public Carta darCarta() {
        if (baraja.isEmpty()) {
            System.out.println("No hay cartas en la baraja");
            return null;
        }
        return baraja.remove(); // Quita y devuelve la primera carta
    }

    public void quemar() {
        if (baraja.isEmpty()) {
            System.out.println("No hay cartas en la baraja");
        }
        baraja.remove(); // Quema una carta
    }
    
    // Ver cartas restantes
    public void mostrarBaraja() {
        System.out.println("Cartas en la baraja: " + baraja.size());
        for (Carta carta : baraja.getCartas()) {
            System.out.println(carta);
        }
    }
    
}
