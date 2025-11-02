package tests;

public class TestRunner {
    public static void main(String[] args) {
        System.out.println("🚀 INICIANDO SUITE COMPLETA DE TESTS\n");
        
        boolean todosPasaron = true;
        
        try {
            TestCarta.main(args);
        } catch (AssertionError e) {
            System.out.println("❌ TestCarta falló: " + e.getMessage());
            todosPasaron = false;
        }
        
        try {
            TestBaraja.main(args);
        } catch (AssertionError e) {
            System.out.println("❌ TestBaraja falló: " + e.getMessage());
            todosPasaron = false;
        }
        
        try {
            TestPlayer.main(args);
        } catch (AssertionError e) {
            System.out.println("❌ TestPlayer falló: " + e.getMessage());
            todosPasaron = false;
        }
        
        try {
            TestDealer.main(args);
        } catch (AssertionError e) {
            System.out.println("❌ TestDealer falló: " + e.getMessage());
            todosPasaron = false;
        }
        
        try {
            TestEvaluadorMano.main(args);
        } catch (AssertionError e) {
            System.out.println("❌ TestEvaluadorMano falló: " + e.getMessage());
            todosPasaron = false;
        }
        
        try {
            TestJuego.main(args);
        } catch (AssertionError e) {
            System.out.println("❌ TestJuego falló: " + e.getMessage());
            todosPasaron = false;
        }
        
        System.out.println("\n" + "=".repeat(50));
        if (todosPasaron) {
            System.out.println("🎉 ¡TODOS LOS TESTS PASARON EXITOSAMENTE!");
        } else {
            System.out.println("❌ Algunos tests fallaron. Revisa los errores arriba.");
        }
        System.out.println("=".repeat(50));
    }
}