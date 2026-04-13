package scenario2_browser;

// Historial de navegador basado en ListaDoble.java
// Usa un puntero current para saber en qué página estamos
public class BrowserHistory {

	private DoubleNode<Page> first;
	private DoubleNode<Page> last;
	private DoubleNode<Page> current;
	private int size;

	// Visitar una página nueva: si estábamos atrás, trunca todo el futuro
	public void visit(Page page) {
		DoubleNode<Page> node = new DoubleNode<>(page);

		if (isEmpty()) {
			first = last = current = node;
		} else {
			// Si hay páginas adelante de current, hay que cortarlas
			if (current.getNext() != null) {
				current.setNext(null);
				last = current;
			}
			// Agregar al final (corregido respecto al fuente original)
			last.setNext(node);
			node.setPrev(last);
			last = node;
			current = node;
		}
		size++;
		// recalcular tamaño porque pudimos haber truncado
		recalculateSize();
	}

	public Page back() {
		if (current == null || current.getPrev() == null) {
			System.out.println("  No hay pagina anterior");
			return currentPage();
		}
		current = current.getPrev();
		return current.getValue();
	}

	public Page forward() {
		if (current == null || current.getNext() == null) {
			System.out.println("  No hay pagina siguiente");
			return currentPage();
		}
		current = current.getNext();
		return current.getValue();
	}

	// Elimina una página por url, reconectando vecinos
	public Page removePage(String url) {
		DoubleNode<Page> aux = first;

		while (aux != null) {
			if (aux.getValue().getUrl().equals(url)) {
				DoubleNode<Page> prev = aux.getPrev();
				DoubleNode<Page> next = aux.getNext();

				if (prev == null) {
					first = next;
				} else {
					prev.setNext(next);
				}

				if (next == null) {
					last = prev;
				} else {
					next.setPrev(prev);
				}

				// Si eliminamos la página actual, mover current
				if (aux == current) {
					if (next != null) {
						current = next;
					} else if (prev != null) {
						current = prev;
					} else {
						current = null; // era la unica
					}
				}

				size--;
				return aux.getValue();
			}
			aux = aux.getNext();
		}
		return null;
	}

	public Page currentPage() {
		if (current == null) return null;
		return current.getValue();
	}

	public boolean isEmpty() {
		return first == null;
	}

	public int getSize() {
		return size;
	}

	// Imprime el historial marcando la página actual con >
	public void show() {
		if (isEmpty()) {
			System.out.println("  (historial vacio)");
			return;
		}
		DoubleNode<Page> aux = first;
		while (aux != null) {
			String marker = (aux == current) ? " > " : "   ";
			System.out.println(marker + aux.getValue());
			aux = aux.getNext();
		}
	}

	// Recalcula el tamaño real recorriendo la lista
	private void recalculateSize() {
		int count = 0;
		DoubleNode<Page> aux = first;
		while (aux != null) {
			count++;
			aux = aux.getNext();
		}
		size = count;
	}
}
