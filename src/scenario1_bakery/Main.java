package scenario1_bakery;

public class Main {

	public static void main(String[] args) {

		BakeryQueue queue = new BakeryQueue();

		// Llegan 5 clientes a la panadería
		System.out.println("=== Sistema de turnos - Panaderia ===\n");

		queue.enqueue(new Customer("Carlos", 1));
		queue.enqueue(new Customer("Maria", 2));
		queue.enqueue(new Customer("Andres", 3));
		queue.enqueue(new Customer("Lucia", 4));
		queue.enqueue(new Customer("Pedro", 5));

		System.out.println("Cola despues de registrar 5 clientes:");
		queue.show();

		// Ver quién sigue
		System.out.println("\nSiguiente en ser atendido: " + queue.peek());

		// Atender a los dos primeros
		System.out.println("\nAtendiendo a: " + queue.dequeue());
		System.out.println("Atendiendo a: " + queue.dequeue());

		System.out.println("\nCola despues de atender 2 clientes:");
		queue.show();

		// Buscar a alguien en la cola
		String buscar = "Lucia";
		Customer found = queue.search(buscar);
		if (found != null) {
			System.out.println("\nSe encontro a " + buscar + ": " + found);
		} else {
			System.out.println("\n" + buscar + " no esta en la cola");
		}

		// Buscar a alguien que ya fue atendido
		buscar = "Carlos";
		found = queue.search(buscar);
		if (found != null) {
			System.out.println("Se encontro a " + buscar + ": " + found);
		} else {
			System.out.println(buscar + " no esta en la cola (ya fue atendido)");
		}

		System.out.println("\nClientes restantes en cola: " + queue.getSize());
	}
}
