package scenario4_game;

public class Player {

	private String name;
	private int id;

	public Player(String name, int id) {
		this.name = name;
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public int getId() {
		return id;
	}

	@Override
	public String toString() {
		return name + " (ID: " + id + ")";
	}
}
