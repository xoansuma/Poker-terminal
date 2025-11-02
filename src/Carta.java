package src;

import java.util.Objects;

public class Carta {
    public enum Palo {
        DIAMANTE("♦"), CORAZON("♥"), TREBOL("♣"), ESPADA("♠");
        
        private final String simbolo;
        
        Palo(String simbolo) {
            this.simbolo = simbolo;
        }
        
        public String getSimbolo() {
            return simbolo;
        }
    }
    
    private Palo palo;
    private int valor;
    
    public Carta(Palo palo, int valor) {
        if (!esValorValido(valor)) {
            throw new IllegalArgumentException("Valor inválido: " + valor);
        }
        this.palo = palo;
        this.valor = valor;
    }

    private boolean esValorValido(int valor) { 
        return valor > 0 && valor <= 13;  // 1-13 para cartas
    }
    
    // Getter para el valor como String (AS, J, Q, K)
    public String getValorComoString() {
        switch(valor) {
            case 1: return "AS";
            case 11: return "J";
            case 12: return "Q";
            case 13: return "K";
            default: return String.valueOf(valor);
        }
    }
    
    @Override
    public String toString() {
        String valorStr = switch(valor) {
            case 1 -> "A";
            case 11 -> "J";
            case 12 -> "Q";
            case 13 -> "K";
            default -> String.valueOf(valor);
        };
        return valorStr + palo.getSimbolo(); // Ej: "A♥", "10♦", "K♠"
    }
    
    // Opcional: versión más descriptiva
    public String toStringDescriptivo() {
        return getValorComoString() + " de " + palo;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Carta carta = (Carta) obj;
        return valor == carta.valor && palo == carta.palo;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(palo, valor);
    }
    
    // Getters
    public Palo getPalo() { return palo; }
    public int getValor() { return valor; }
}