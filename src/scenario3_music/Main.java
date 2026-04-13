package scenario3_music;

public class Main {

	public static void main(String[] args) {

		Playlist playlist = new Playlist();

		System.out.println("=== Lista de Reproduccion Circular ===\n");

		// Agregar 4 canciones
		playlist.add(new Song("Bohemian Rhapsody", "Queen"));
		playlist.add(new Song("Hotel California", "Eagles"));
		playlist.add(new Song("Stairway to Heaven", "Led Zeppelin"));
		playlist.add(new Song("Imagine", "John Lennon"));

		System.out.println("Playlist completa:");
		playlist.show();
		System.out.println("\nSonando ahora: " + playlist.currentSong());

		// Llamar next 8 veces para mostrar que da la vuelta
		System.out.println("\n--- Reproduciendo 8 veces next() para ver el ciclo ---");
		for (int i = 1; i <= 8; i++) {
			Song s = playlist.next();
			System.out.println("  next() #" + i + ": " + s);
		}

		// Eliminar una canción
		System.out.println("\n--- Eliminando 'Hotel California' ---");
		playlist.remove("Hotel California");
		System.out.println("Playlist actualizada:");
		playlist.show();

		// Seguir recorriendo para ver que el ciclo sigue funcionando
		System.out.println("\n--- 4 next() mas despues de eliminar ---");
		for (int i = 1; i <= 4; i++) {
			Song s = playlist.next();
			System.out.println("  next() #" + i + ": " + s);
		}

		System.out.println("\nCanciones en playlist: " + playlist.getSize());
	}
}
