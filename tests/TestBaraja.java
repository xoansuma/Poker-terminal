package tests;

import src.Baraja;
import src.Carta;

public class TestBaraja {
    public static void main(String[] args) {
        System.out.println("=== TEST BARAJA ===");
        
        // Test 1: Inicialización
        Baraja baraja = new Baraja();
        assert baraja.cartasRestantes() == 52 : "❌ Baraja no tiene 52 cartas";
        assert !baraja.isEmpty() : "❌ Baraja no debería estar vacía";
        System.out.println("✅ Inicialización - OK");
        
        // Test 2: Repartir cartas
        int cartasIniciales = baraja.cartasRestantes();
        Carta carta1 = baraja.remove();
        Carta carta2 = baraja.remove();
        
        assert carta1 != null : "❌ Carta 1 es null";
        assert carta2 != null : "❌ Carta 2 es null";
        assert carta1 != carta2 : "❌ Cartas deberían ser diferentes";
        assert baraja.cartasRestantes() == cartasIniciales - 2 : "❌ Conteo de cartas incorrecto";
        System.out.println("✅ Repartir cartas - OK");
        
        // Test 3: Reinicialización
        baraja.inicializarBaraja();
        assert baraja.cartasRestantes() == 52 : "❌ Baraja no se reinicializó correctamente";
        System.out.println("✅ Reinicialización - OK");
        
        // Test 4: Barajar
        Baraja baraja1 = new Baraja();
        Baraja baraja2 = new Baraja();
        
        // Las barajas sin barajar deberían ser iguales
        boolean diferentes = false;
        for (int i = 0; i < 10; i++) {
            if (!baraja1.remove().equals(baraja2.remove())) {
                diferentes = true;
                break;
            }
        }
        assert !diferentes : "❌ Barajas sin barajar deberían ser iguales";
        System.out.println("✅ Barajar - OK");
        
        System.out.println("🎉 Todos los tests de Baraja pasaron!\n");
    }
}