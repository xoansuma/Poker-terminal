package tests;

import src.Dealer;
import src.Baraja;
import src.Carta;

public class TestDealer {
    public static void main(String[] args) {
        System.out.println("=== TEST DEALER ===");
        
        // Test 1: Creación
        Baraja baraja = new Baraja();
        Dealer dealer = new Dealer(baraja);
        assert dealer != null : "❌ Dealer no creado";
        System.out.println("✅ Creación dealer - OK");
        
        // Test 2: Barajar
        int cartasAntes = baraja.cartasRestantes();
        dealer.barajar();
        assert baraja.cartasRestantes() == cartasAntes : "❌ Barajar no debería cambiar número de cartas";
        System.out.println("✅ Barajar - OK");
        
        // Test 3: Repartir carta
        Carta carta = dealer.darCarta();
        assert carta != null : "❌ Carta repartida es null";
        assert baraja.cartasRestantes() == 51 : "❌ Debería quedar una carta menos";
        System.out.println("✅ Repartir carta - OK");
        
        // Test 4: Quemar carta
        int cartasAntesQuemar = baraja.cartasRestantes();
        dealer.quemar();
        assert baraja.cartasRestantes() == cartasAntesQuemar - 1 : "❌ Quemar debería reducir cartas";
        System.out.println("✅ Quemar carta - OK");
        
        System.out.println("🎉 Todos los tests de Dealer pasaron!\n");
    }
}