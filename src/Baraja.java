package src;


import java.util.ArrayList;
import java.util.List;

public class Baraja {
    private List<Carta> cartas;
    
    public Baraja() {
        this.cartas = new ArrayList<>();
        inicializarBaraja();
    }
    
    public void inicializarBaraja() {
        cartas.clear();
        for (Carta.Palo palo : Carta.Palo.values()) {
            for (int valor = 1; valor <= 13; valor++) {
                cartas.add(new Carta(palo, valor));
            }
        }
    }
    
    public List<Carta> getCartas() {
        return cartas;
    }
    
    

    public void barajar() {
        java.util.Collections.shuffle(cartas);
    }
    
    public int cartasRestantes() {
        return cartas.size();
    }

    public boolean isEmpty(){
        return cartas.isEmpty();
    }

    public Carta remove(){
        return cartas.remove(0);
    }

    public int size() {
        return cartas.size();
    }
}