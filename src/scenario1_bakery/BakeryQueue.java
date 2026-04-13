package scenario1_bakery;

// Cola para sistema de turnos, adaptada de Cola.java (lista simple con head y tail)
public class BakeryQueue {

	private Node<Customer> head;
	private Node<Customer> tail;
	private int size;

	public void enqueue(Customer customer) {
		Node<Customer> node = new Node<>(customer);

		if (isEmpty()) {
			head = tail = node;
		} else {
			tail.setNext(node);
			tail = node;
		}
		size++;
	}

	// Atiende al siguiente cliente (lo saca de la cola)
	public Customer dequeue() {
		if (isEmpty()) {
			throw new RuntimeException("La cola esta vacia, no hay clientes");
		}

		Customer data = head.getValue();
		head = head.getNext();

		if (head == null) {
			tail = null;
		}

		size--;
		return data;
	}

	// Consulta quién sigue sin sacarlo
	public Customer peek() {
		if (isEmpty()) {
			throw new RuntimeException("No hay nadie en la cola");
		}
		return head.getValue();
	}

	// Busca un cliente por nombre recorriendo toda la cola
	public Customer search(String name) {
		Node<Customer> aux = head;
		while (aux != null) {
			if (aux.getValue().getName().equals(name)) {
				return aux.getValue();
			}
			aux = aux.getNext();
		}
		return null;
	}

	public boolean isEmpty() {
		return head == null;
	}

	public int getSize() {
		return size;
	}

	// Muestra la cola completa en orden
	public void show() {
		if (isEmpty()) {
			System.out.println("  (cola vacia)");
			return;
		}
		Node<Customer> aux = head;
		int pos = 1;
		while (aux != null) {
			System.out.println("  " + pos + ". " + aux.getValue());
			aux = aux.getNext();
			pos++;
		}
	}
}
