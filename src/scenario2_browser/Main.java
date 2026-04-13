package scenario2_browser;

public class Main {

	public static void main(String[] args) {

		BrowserHistory history = new BrowserHistory();

		System.out.println("=== Historial de Navegador ===\n");

		// Visitar 4 páginas
		history.visit(new Page("google.com", "Google"));
		history.visit(new Page("youtube.com", "YouTube"));
		history.visit(new Page("github.com", "GitHub"));
		history.visit(new Page("stackoverflow.com", "StackOverflow"));

		System.out.println("Historial despues de visitar 4 paginas:");
		history.show();
		System.out.println("Pagina actual: " + history.currentPage());

		// Retroceder 2 veces
		System.out.println("\n--- Retrocediendo 2 veces ---");
		history.back();
		history.back();
		System.out.println("Pagina actual: " + history.currentPage());
		System.out.println("\nHistorial (la actual se marca con >):");
		history.show();

		// Avanzar 1 vez
		System.out.println("\n--- Avanzando 1 vez ---");
		history.forward();
		System.out.println("Pagina actual: " + history.currentPage());

		// Visitar una nueva pagina estando en el medio -> trunca el futuro
		System.out.println("\n--- Visitando wikipedia (trunca lo que estaba adelante) ---");
		history.visit(new Page("wikipedia.org", "Wikipedia"));
		System.out.println("Historial despues de truncar:");
		history.show();

		// Intentar avanzar (no debería haber nada)
		System.out.println("\n--- Intentando avanzar ---");
		history.forward();

		// Eliminar una página del historial
		System.out.println("\n--- Eliminando YouTube del historial ---");
		history.removePage("youtube.com");
		System.out.println("Historial actualizado:");
		history.show();

		System.out.println("\nTotal de paginas en historial: " + history.getSize());
	}
}
