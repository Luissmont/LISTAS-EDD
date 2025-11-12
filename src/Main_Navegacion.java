public class Main_Navegacion {
    public static void main(String[] args) {
        HistorialNavegacion historial = new HistorialNavegacion();

        historial.agregarPagina("google.com", "Google");
        historial.agregarPagina("youtube.com", "YouTube");
        historial.agregarPagina("github.com", "GitHub");

        historial.mostrarHistorial();
        historial.navegarAtras();
        historial.navegarAtras();
        historial.navegarAtras();

        historial.navegarAdelante();
        historial.navegarAdelante();
        historial.navegarAdelante();

        historial.agregarPagina("reddit.com", "Reddit");

        historial.mostrarHistorial();

        historial.buscarPagina("google.com");
        historial.buscarPagina("twitter.com");

        System.out.println("\n PRUEBA LIMITE ");
        for (int i = 5; i <= 12; i++) {
            historial.agregarPagina("pagina" + i + ".com", "Pagina " + i);
        }
        historial.mostrarHistorial();

        historial.limpiarHistorial();
        historial.mostrarHistorial();
    }
}