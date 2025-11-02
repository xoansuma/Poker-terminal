package tests;

import src.Carta;

public class TestCarta {
    public static void main(String[] args) {
        System.out.println("=== TEST CARTA ===");
        
        // Test 1: Creación básica
        Carta asCorazones = new Carta(Carta.Palo.CORAZON, 1);
        assert asCorazones.getPalo() == Carta.Palo.CORAZON : "❌ Palo incorrecto";
        assert asCorazones.getValor() == 1 : "❌ Valor incorrecto";
        System.out.println("✅ Creación básica - OK");
        
        // Test 2: Valores como string
        assert "AS".equals(asCorazones.getValorComoString()) : "❌ Valor AS incorrecto";
        
        Carta reyPicas = new Carta(Carta.Palo.ESPADA, 13);
        assert "K".equals(reyPicas.getValorComoString()) : "❌ Valor K incorrecto";
        
        Carta diezDiamantes = new Carta(Carta.Palo.DIAMANTE, 10);
        assert "10".equals(diezDiamantes.getValorComoString()) : "❌ Valor 10 incorrecto";
        System.out.println("✅ Valores como string - OK");
        
        // Test 3: Validación de valores
        try {
            new Carta(Carta.Palo.DIAMANTE, 15);
            assert false : "❌ Debería haber lanzado excepción";
        } catch (IllegalArgumentException e) {
            assert e.getMessage().contains("inválido") : "❌ Mensaje de error incorrecto";
        }
        System.out.println("✅ Validación valores - OK");
        
        // Test 4: toString()
        String toStringAs = asCorazones.toString();
        assert toStringAs.contains("A") || toStringAs.contains("1") : "❌ toString() AS incorrecto";
        System.out.println("✅ toString() - OK");
        
        System.out.println("🎉 Todos los tests de Carta pasaron!\n");
    }
}