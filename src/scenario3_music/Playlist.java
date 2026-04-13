package scenario3_music;

// Playlist circular basada en ListaSimpleCircular.java
// last.next siempre apunta a first (ciclo cerrado)
public class Playlist {

	private Node<Song> first;
	private Node<Song> last;
	private Node<Song> current;
	private int size;

	// Agrega una canción al final de la playlist
	public void add(Song song) {
		Node<Song> node = new Node<>(song);

		if (isEmpty()) {
			first = last = node;
			node.setNext(node); // se apunta a sí mismo, o sea circular desde el inicio
		} else {
			node.setNext(first);   // el nuevo apunta al primero
			last.setNext(node);    // el último viejo apunta al nuevo
			last = node;           // actualizar último
		}

		// la primera canción que se agrega empieza a sonar
		if (current == null) {
			current = first;
		}
		size++;
	}

	// Avanza a la siguiente canción (da la vuelta automáticamente)
	public Song next() {
		if (isEmpty()) {
			throw new RuntimeException("La playlist esta vacia");
		}
		current = current.getNext();
		return current.getValue();
	}

	// Elimina una canción por título
	public Song remove(String title) {
		if (isEmpty()) {
			throw new RuntimeException("Playlist vacia, nada que eliminar");
		}

		Node<Song> aux = first;
		Node<Song> prev = last; // en circular, el anterior al primero es el último

		// recorrer exactamente size veces para no caer en loop infinito
		for (int i = 0; i < size; i++) {
			if (aux.getValue().getTitle().equals(title)) {

				if (size == 1) {
					// era la única canción
					first = last = current = null;
				} else {
					prev.setNext(aux.getNext());

					if (aux == first) {
						first = aux.getNext();
					}
					if (aux == last) {
						last = prev;
					}
					// si eliminamos la que estaba sonando, pasar a la siguiente
					if (aux == current) {
						current = aux.getNext();
					}
				}

				size--;
				return aux.getValue();
			}
			prev = aux;
			aux = aux.getNext();
		}

		return null; // no se encontró
	}

	public Song currentSong() {
		if (current == null) return null;
		return current.getValue();
	}

	public boolean isEmpty() {
		return first == null;
	}

	public int getSize() {
		return size;
	}

	// Muestra la playlist completa, recorriendo exactamente size nodos
	public void show() {
		if (isEmpty()) {
			System.out.println("  (playlist vacia)");
			return;
		}
		Node<Song> aux = first;
		for (int i = 0; i < size; i++) {
			String marker = (aux == current) ? " > " : "   ";
			System.out.println(marker + (i + 1) + ". " + aux.getValue());
			aux = aux.getNext();
		}
	}
}
