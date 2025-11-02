package tests;

import src.EvaluadorMano;
import src.Player;
import src.Carta;
import java.util.Arrays;
import java.util.List;

public class TestEvaluadorMano {
    public static void main(String[] args) {
        System.out.println("=== TEST EVALUADOR MANO ===");
        
        // Test 1: Escalera Color
        List<Carta> escaleraColor = Arrays.asList(
            new Carta(Carta.Palo.CORAZON, 10),
            new Carta(Carta.Palo.CORAZON, 11),
            new Carta(Carta.Palo.CORAZON, 12),
            new Carta(Carta.Palo.CORAZON, 13),
            new Carta(Carta.Palo.CORAZON, 1)
        );
        
        String tipoMano = EvaluadorMano.obtenerTipoMano(escaleraColor);
        assert "ESCALERA COLOR".equals(tipoMano) : "❌ Debería ser Escalera Color, es: " + tipoMano;
        System.out.println("✅ Escalera Color - OK");
        
        // Test 2: Pareja
        List<Carta> pareja = Arrays.asList(
            new Carta(Carta.Palo.CORAZON, 1),
            new Carta(Carta.Palo.DIAMANTE, 1),
            new Carta(Carta.Palo.ESPADA, 5),
            new Carta(Carta.Palo.TREBOL, 8),
            new Carta(Carta.Palo.CORAZON, 10)
        );
        
        tipoMano = EvaluadorMano.obtenerTipoMano(pareja);
        assert tipoMano.startsWith("PAREJA") : "❌ Debería ser Pareja, es: " + tipoMano;
        System.out.println("✅ Pareja - OK");
        
        // Test 3: Determinar ganador
        Player jugador1 = new Player(1000, 1);
        Player jugador2 = new Player(1000, 2);
        
        // Jugador 1 tiene pareja de Ases (mejor mano)
        jugador1.recibirCarta(new Carta(Carta.Palo.CORAZON, 1));
        jugador1.recibirCarta(new Carta(Carta.Palo.DIAMANTE, 1));
        
        // Jugador 2 tiene cartas bajas
        jugador2.recibirCarta(new Carta(Carta.Palo.ESPADA, 2));
        jugador2.recibirCarta(new Carta(Carta.Palo.TREBOL, 3));
        
        List<Carta> mesa = Arrays.asList(
            new Carta(Carta.Palo.CORAZON, 5),
            new Carta(Carta.Palo.DIAMANTE, 8),
            new Carta(Carta.Palo.ESPADA, 10),
            new Carta(Carta.Palo.TREBOL, 12),
            new Carta(Carta.Palo.CORAZON, 13)
        );
        
        List<Player> jugadores = Arrays.asList(jugador1, jugador2);
        Player ganador = EvaluadorMano.determinarGanador(jugadores, mesa);
        
        assert ganador == jugador1 : "❌ Jugador 1 debería ganar con pareja de Ases";
        System.out.println("✅ Determinar ganador - OK");
        
        // Test 4: Carta Alta
        List<Carta> cartaAlta = Arrays.asList(
            new Carta(Carta.Palo.CORAZON, 2),
            new Carta(Carta.Palo.DIAMANTE, 5),
            new Carta(Carta.Palo.ESPADA, 8),
            new Carta(Carta.Palo.TREBOL, 10),
            new Carta(Carta.Palo.CORAZON, 13)
        );
        
        tipoMano = EvaluadorMano.obtenerTipoMano(cartaAlta);
        assert tipoMano.startsWith("CARTA ALTA") : "❌ Debería ser Carta Alta, es: " + tipoMano;
        System.out.println("✅ Carta Alta - OK");
        
        System.out.println("🎉 Todos los tests de EvaluadorMano pasaron!\n");
    }
}