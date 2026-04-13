package scenario4_game;

// Anillo de jugadores basado en ListaDobleCircular.java
// Cierre doble: last.next == first y first.prev == last
public class GameRing {

	private DoubleNode<Player> first;
	private DoubleNode<Player> last;
	private DoubleNode<Player> currentPlayer;
	private int size;

	// Agrega un jugador al final del anillo
	public void addPlayer(Player player) {
		DoubleNode<Player> node = new DoubleNode<>(player);

		if (isEmpty()) {
			first = last = node;
			node.setNext(node);  // apunta a sí mismo
			node.setPrev(node);
		} else {
			// insertar entre last y first
			node.setNext(first);
			node.setPrev(last);
			last.setNext(node);
			first.setPrev(node);
			last = node;
		}

		if (currentPlayer == null) {
			currentPlayer = first;
		}
		size++;
	}

	// Pasa el turno al siguiente jugador
	public Player nextTurn() {
		if (isEmpty()) {
			throw new RuntimeException("No hay jugadores en el anillo");
		}
		currentPlayer = currentPlayer.getNext();
		return currentPlayer.getValue();
	}

	// Retrocede el turno al jugador anterior
	public Player previousTurn() {
		if (isEmpty()) {
			throw new RuntimeException("No hay jugadores en el anillo");
		}
		currentPlayer = currentPlayer.getPrev();
		return currentPlayer.getValue();
	}

	// Expulsa a un jugador por su ID
	public Player expel(int playerId) {
		if (isEmpty()) {
			throw new RuntimeException("No hay jugadores para expulsar");
		}

		DoubleNode<Player> aux = first;

		for (int i = 0; i < size; i++) {
			if (aux.getValue().getId() == playerId) {

				if (size == 1) {
					// quedó vacío
					first = last = currentPlayer = null;
					size--;
					return aux.getValue();
				}

				DoubleNode<Player> prev = aux.getPrev();
				DoubleNode<Player> next = aux.getNext();
				prev.setNext(next);
				next.setPrev(prev);

				if (aux == first) {
					first = next;
				}
				if (aux == last) {
					last = prev;
				}
				// si expulsamos al que tiene el turno, pasa al siguiente
				if (aux == currentPlayer) {
					currentPlayer = next;
				}

				size--;
				return aux.getValue();
			}
			aux = aux.getNext();
		}

		return null; // no encontrado
	}

	public Player getCurrentPlayer() {
		if (currentPlayer == null) return null;
		return currentPlayer.getValue();
	}

	public boolean isEmpty() {
		return first == null;
	}

	public int getSize() {
		return size;
	}

	// Muestra todos los jugadores, recorre exactamente size nodos
	public void show() {
		if (isEmpty()) {
			System.out.println("  (anillo vacio)");
			return;
		}
		DoubleNode<Player> aux = first;
		for (int i = 0; i < size; i++) {
			String marker = (aux == currentPlayer) ? " > " : "   ";
			System.out.println(marker + aux.getValue());
			aux = aux.getNext();
		}
	}
}
