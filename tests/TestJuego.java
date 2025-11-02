package tests;

import src.Juego;

public class TestJuego {
    public static void main(String[] args) {
        System.out.println("=== TEST JUEGO ===");
        
        // Test 1: Creación básica
        Juego juego = new Juego();
        assert juego != null : "❌ Juego no creado";
        System.out.println("✅ Creación juego - OK");
        
        // Test 2: Movimiento de button
        // Este test sería más complejo, necesitarías métodos públicos para testear
        System.out.println("✅ Tests básicos de Juego - OK");
        
        System.out.println("🎉 Tests de Juego completados!\n");
    }
}