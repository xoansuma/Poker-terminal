import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;


public class Juego {


    private Baraja baraja;
    private Dealer dealer;
    private List<Player> jugadores = new ArrayList<>();
    private List<Carta> mesaCartas = new ArrayList<>();
    private int bote = 0;
    private int iniBanca;
    private Scanner scanner = new Scanner(System.in); 
    private int button = 0;
    private int numJugadores = 0;
    private int ciega = 50;
    private int apuestaMaximaActual = 0;

    public void Partida(){

        iniciarJuego();

        while(true){
            inicioRonda();
            repartir();
            repartir();
            aplicarCiegas();
            rondaDeApuestas();
            flop();
            rondaDeApuestas();
            turn();
            rondaDeApuestas();
            river();
            rondaDeApuestas();
            determinarGanador();

            if(jugadores.size()==1) break;
        }


        cleanup();

    }

    private void determinarGanador() {
        List<Player> jugadoresActivos = jugadores.stream()
            .filter(Player::Estado)
            .collect(Collectors.toList());
        
        System.out.println("\n\n=== RESULTADOS FINALES ===");
        
        if (jugadoresActivos.size() == 1) {
            // Solo queda un jugador
            Player ganador = jugadoresActivos.get(0);
            ganador.sumarBanca(bote);
            System.out.println("🎉 " + ganador.getId() + " gana " + bote + " por ser el único activo");
            System.out.println("💰 Banca actual: " + ganador.getBanca());
        } else {
            // Mostrar la mano de CADA jugador activo
            System.out.println("--- MANOS DE LOS JUGADORES ---");
            for (Player jugador : jugadoresActivos) {
                List<Carta> manoCompleta = new ArrayList<>();
                manoCompleta.addAll(jugador.getCartas());
                manoCompleta.addAll(mesaCartas);
                
                String tipoMano = EvaluadorMano.obtenerTipoMano(manoCompleta);
                System.out.println("Jugador " + jugador.getId() + ": " + tipoMano + 
                                " | Cartas: " + jugador.getCartas() + 
                                " | Banca: " + jugador.getBanca());
            }
            
            // Evaluar ganador
            Player ganador = EvaluadorMano.determinarGanador(jugadoresActivos, mesaCartas);
            ganador.sumarBanca(bote);
            
            // Mostrar info del ganador
            List<Carta> manoGanadora = new ArrayList<>();
            manoGanadora.addAll(ganador.getCartas());
            manoGanadora.addAll(mesaCartas);
            String tipoManoGanadora = EvaluadorMano.obtenerTipoMano(manoGanadora);
            
            System.out.println("\n🎉 GANADOR: Jugador " + ganador.getId());
            System.out.println("🏆 Mano ganadora: " + tipoManoGanadora);
            System.out.print("🃏 Cartas propias: " + ganador.getCartas() + "Cartas en mesa ");
            mostrarMesa();
            System.out.println("💰 Gana bote de: " + bote);
            System.out.println("💵 Banca actual: " + ganador.getBanca());
        }
        
        // Resetear para siguiente mano
        bote = 0;
        mesaCartas.clear();
        moveButton();
        
        // Remover jugadores sin fichas
        jugadores.removeIf(jugador -> jugador.getBanca() <= 0);
    }

    private void inicioRonda(){
        dealer.barajar();
        apuestaMaximaActual = 0;
        for (int i = 0; i < numJugadores; i++) {
            int posicionActual = (button + i) % numJugadores;
            jugadores.get(posicionActual).Activar();;
            jugadores.get(posicionActual).limpiarMano();;
        }
        moveButton();
    }

    private void mostrarMesa(){
        for (Carta carta : mesaCartas) {
        System.out.println(carta);
        }
    }

    public void flop() {
        System.out.println("\n\n=== FLOP ===");
        dealer.quemar();
        this.apuestaMaximaActual = 0;
        for (int i = 0; i < 3; i++) {
            mesaCartas.add(dealer.darCarta());
            
        }
        mostrarMesa();

    }

    public void turn() {
        System.out.println("\n\n=== TURN ===");
        this.apuestaMaximaActual = 0;
        dealer.quemar();
        mesaCartas.add(dealer.darCarta());
        mostrarMesa();
    }

    public void river() {
        System.out.println("\n\n=== RIVER ===");
        this.apuestaMaximaActual = 0;
        dealer.quemar();
        mesaCartas.add(dealer.darCarta());
        mostrarMesa();
    }

    private void aplicarCiegas(){
        for (int i = 0; i < numJugadores; i++) {
            int posicionActual = (button + i +1) % numJugadores;
            if(i==0){
                jugadores.get(posicionActual).restarBanca(ciega/2);
                this.bote += ciega/2;
            }
            if(i==1){ 
                jugadores.get(posicionActual).restarBanca(ciega);
                this.bote += ciega;;
                break;
            }
        }
    }

    private void repartir(){
        for (int i = 0; i < numJugadores; i++) {
            int posicionActual = (button + i) % numJugadores;
            jugadores.get(posicionActual).recibirCarta(dealer.darCarta());;
        }
    }       

    private void rondaDeApuestas(){
        for (int i = 0; i < numJugadores; i++) {
            int posicionActual = (button + i) % numJugadores;
            Player jugador = jugadores.get(posicionActual);
            
            // Solo gestionar turno si está jugando
            if (jugador.Estado()) {

                gestionarTurno(jugador);
            }
        }
    }

    private void gestionarTurno(Player jugador) {
        List<Carta> manoGanadora = new ArrayList<>();
        manoGanadora.addAll(jugador.getCartas());
        manoGanadora.addAll(mesaCartas);
        String tipoMano = EvaluadorMano.obtenerTipoMano(manoGanadora);
        System.out.println("Jugador " + jugador.getId() + ": " + tipoMano);
        String accion = jugador.Turno(apuestaMaximaActual);  // Player decide qué puede hacer
        
        switch(accion) {
            case "BET":
                int apuesta = jugador.decidirApuesta(apuestaMaximaActual);
                procesarApuesta(jugador, apuesta);
                break;
            case "VER":
                procesarApuesta(jugador, apuestaMaximaActual);
                break;
            case "PASAR":
                Pasar(jugador);
                break;
            case "FOLD":
                Fold(jugador);
                break;
        }
    }

    private void procesarApuesta(Player jugador, int apuesta) {
        if (apuesta > apuestaMaximaActual) {
            apuestaMaximaActual = apuesta;
        }
        jugador.restarBanca(apuesta);
        this.bote += apuesta;
        System.out.println("Jugador " + jugador.getId() + " apuesta " + apuesta + "\n\n");
    }

    public void Pasar(Player jugador){
        System.out.print("El jugador " + jugador.getId() + " pasa\n\n");
    }

    public void Fold(Player jugador){
        System.out.print("El jugador " + jugador.getId() + " se retira\n\n");
        jugador.Desactivar();
    }



    private void iniciarJuego() {
        iniBanca = pedirIniBanca();
        numJugadores = pedirNumeroJugadores();
        iniciarJugadores(numJugadores);
        this.baraja = new Baraja();
        baraja.inicializarBaraja();
        this.dealer = new Dealer(baraja);
    }

    public void moveButton() {
        // Suma 1 al button y vuelve al primero si llega al final
        button = (button + 1) % jugadores.size();
    }

    private int pedirIniBanca(){
        int iniBanca = 0;
        
        while (true) {
            try {
                System.out.print("Ingrese banca inicial: ");
                iniBanca = scanner.nextInt();
                
                if (iniBanca >= 1000) {
                    break;  // Número válido, salir del bucle
                } else {
                    System.out.println("Error: Debe ser mínimo 1000");
                }
            } catch (Exception e) {
                System.out.println("Error: Ingresa un número válido");
                scanner.nextLine(); // Limpiar buffer
            }
        }
        
        return iniBanca;
    }

    private void iniciarJugadores(int n){
        for(int i = 0; i < n; i++){
        Player jugador = new Player(iniBanca, i);
        jugadores.add(jugador);
    }
    }

    private int pedirNumeroJugadores() {
        int numJugadores = 0;
        
        while (true) {
            try {
                System.out.print("¿Cuántos jugadores? (2-8): ");
                numJugadores = scanner.nextInt();
                
                if (numJugadores >= 2 && numJugadores <= 8) {
                    break;  // Número válido, salir del bucle
                } else {
                    System.out.println("Error: Debe ser entre 2 y 8 jugadores");
                }
            } catch (Exception e) {
                System.out.println("Error: Ingresa un número válido");
                scanner.nextLine(); // Limpiar buffer
            }
        }
        
        return numJugadores;
    }

    private void cleanup() {
        // 1. Cerrar Scanner
        if (scanner != null) {
            scanner.close();
            scanner = null;
        }
        
        // 2. Limpiar jugadores
        if (jugadores != null) {
            jugadores.clear();
            jugadores = null;  // Opcional: ayuda al garbage collector
        }
        
        // 3. Limpiar dealer y baraja
        dealer = null;
        baraja = null;
        
        // 4. Resetear bote
        bote = 0;
        
        System.out.println("✅ Recursos liberados - Juego terminado");
    }
}