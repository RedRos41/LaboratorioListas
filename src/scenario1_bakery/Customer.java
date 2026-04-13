package scenario1_bakery;

public class Customer {

	private String name;
	private int turn;

	public Customer(String name, int turn) {
		this.name = name;
		this.turn = turn;
	}

	public String getName() {
		return name;
	}

	public int getTurn() {
		return turn;
	}

	@Override
	public String toString() {
		return "Turno #" + turn + " - " + name;
	}
}
