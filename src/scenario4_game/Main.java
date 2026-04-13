package scenario4_game;

public class Main {

	public static void main(String[] args) {

		GameRing ring = new GameRing();

		System.out.println("=== Juego por Turnos (Anillo Circular Doble) ===\n");

		// Agregar 5 jugadores
		ring.addPlayer(new Player("Ana", 1));
		ring.addPlayer(new Player("Bruno", 2));
		ring.addPlayer(new Player("Camila", 3));
		ring.addPlayer(new Player("Diego", 4));
		ring.addPlayer(new Player("Elena", 5));

		System.out.println("Jugadores en el anillo:");
		ring.show();
		System.out.println("\nTurno actual: " + ring.getCurrentPlayer());

		// Avanzar 3 turnos
		System.out.println("\n--- Avanzando 3 turnos ---");
		for (int i = 0; i < 3; i++) {
			Player p = ring.nextTurn();
			System.out.println("  Turno de: " + p);
		}

		// Retroceder 2 turnos
		System.out.println("\n--- Retrocediendo 2 turnos ---");
		for (int i = 0; i < 2; i++) {
			Player p = ring.previousTurn();
			System.out.println("  Turno de: " + p);
		}

		System.out.println("\nEstado actual del anillo:");
		ring.show();

		// Expulsar al jugador del medio (Camila, ID 3)
		System.out.println("\n--- Expulsando a Camila (ID 3) ---");
		Player expelled = ring.expel(3);
		System.out.println("Expulsada: " + expelled);

		System.out.println("\nAnillo despues de la expulsion:");
		ring.show();

		// Seguir el ciclo para demostrar que funciona sin la expulsada
		System.out.println("\n--- 6 turnos mas para ver el ciclo sin Camila ---");
		for (int i = 1; i <= 6; i++) {
			Player p = ring.nextTurn();
			System.out.println("  Turno #" + i + ": " + p);
		}

		System.out.println("\nJugadores restantes: " + ring.getSize());
	}
}
