package tests;

import src.Player;
import src.Carta;

public class TestPlayer {
    public static void main(String[] args) {
        System.out.println("=== TEST PLAYER ===");
        
        // Test 1: Creación y estado inicial
        Player jugador = new Player(1000, 1);
        assert jugador.getId() == 1 : "❌ ID incorrecto";
        assert jugador.getBanca() == 1000 : "❌ Banca inicial incorrecta";
        assert jugador.Estado() : "❌ Debería estar activo inicialmente";
        System.out.println("✅ Creación player - OK");
        
        // Test 2: Recibir cartas
        Carta carta1 = new Carta(Carta.Palo.CORAZON, 1);
        Carta carta2 = new Carta(Carta.Palo.ESPADA, 13);
        jugador.recibirCarta(carta1);
        jugador.recibirCarta(carta2);
        
        assert jugador.getCartas().size() == 2 : "❌ Número de cartas incorrecto";
        assert jugador.getCartas().contains(carta1) : "❌ Carta 1 no encontrada";
        assert jugador.getCartas().contains(carta2) : "❌ Carta 2 no encontrada";
        System.out.println("✅ Recibir cartas - OK");
        
        // Test 3: Operaciones de banca
        int bancaInicial = jugador.getBanca();
        jugador.restarBanca(100);
        assert jugador.getBanca() == bancaInicial - 100 : "❌ Resta de banca incorrecta";
        
        jugador.sumarBanca(50);
        assert jugador.getBanca() == bancaInicial - 50 : "❌ Suma de banca incorrecta";
        System.out.println("✅ Operaciones banca - OK");
        
        // Test 4: Estado del jugador
        jugador.Desactivar();
        assert !jugador.Estado() : "❌ Debería estar desactivado";
        
        jugador.Activar();
        assert jugador.Estado() : "❌ Debería estar activado";
        System.out.println("✅ Estado jugador - OK");
        
        // Test 5: Limpiar mano
        jugador.limpiarMano();
        assert jugador.getCartas().isEmpty() : "❌ Mano debería estar vacía";
        System.out.println("✅ Limpiar mano - OK");
        
        System.out.println("🎉 Todos los tests de Player pasaron!\n");
    }
}