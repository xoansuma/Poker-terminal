package src;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Player {

    private ArrayList <Carta> Mano;
    private int banca;
    private int Id;
    private Scanner scanner;
    private boolean estado;


    public void recibirCarta(Carta carta){
        Mano.add(carta);
    }


    public Player(int banca, int Id) {
        this.Mano = new ArrayList<>();
        this.banca = banca;
        this.Id=Id;
        this.estado = true;
        this.scanner = new Scanner(System.in);

    }

    public int decidirApuesta(int apuestaMinima) {
        int apuesta;
        while (true) {
            System.out.print("Cantidad de la apuesta (mínimo " + apuestaMinima + "): ");
            apuesta = scanner.nextInt();
            
            if (apuesta >= apuestaMinima && apuesta <= getBanca()) {
                break;
            }
            System.out.println("Error: Apuesta debe ser >= " + apuestaMinima + " y <= " + getBanca());
        }
        return apuesta;
    }

    public void mostrarMano() {
        System.out.println("Mano del Jugador " + this.Id + ":");
        for (Carta carta : Mano) {
            System.out.print(carta + " ");
        }
        System.out.println();
    }

    public String Turno(int apuestaMinima) {
        System.out.println("\n--- Tu mano ---");
        mostrarMano();
        System.out.println("Tus fichas: " + this.banca);
        System.out.println("Apuesta mínima requerida: " + apuestaMinima);
        
        // Mostrar opciones válidas según contexto
        if (apuestaMinima == 0) {
            System.out.print("1 --> Pasar \n2 --> Bet \n3 --> Fold");
        } else {
            System.out.print("2 --> Subir \n3 --> Fold \n4 --> Ver (" + apuestaMinima + ")");
            // No mostrar "Pasar" si hay apuesta pendiente
        }
        
        int decision = scanner.nextInt();
        
        // Validar que la decisión sea válida
        if (apuestaMinima > 0 && decision == 1) {
            System.out.println("No puedes pasar con apuesta pendiente");
            return Turno(apuestaMinima); // Volver a preguntar
        }
        
        return switch(decision) {
            case 1 -> "PASAR";
            case 2 -> "BET";
            case 3 -> "FOLD";
            case 4 -> "VER";
            default -> "FOLD";
        };
    }

    public void limpiarMano() {
        Mano.clear();
    }
    
    public List<Carta> getCartas() {
        return new ArrayList<>(Mano);
    }

    public void sumarBanca(int cantidad) {
        this.banca += cantidad;
    }

    public int getBanca(){
        return this.banca;
    }

    public void restarBanca(int aux){
        this.banca -= aux;
    }

    public int getId(){
        return this.Id;
    }

    public void Activar(){
        this.estado = true;
    }

    public void Desactivar(){
        this.estado = false;
    }

    public boolean Estado(){
        return this.estado;
    }
}
