public class Main_Playlist {
    public static void main(String[] args) {
        PlaylistCircular playlist = new PlaylistCircular();

        playlist.agregarCancion("Cama y Mesa", "Roberto Carlos");
        playlist.agregarCancion("Chavalitas", "Fuerza Regida");
        playlist.agregarCancion("Desvelado", "Bobby Pulido");
        playlist.agregarCancion("Si Yo Fuera Él", "Cardenales de Nuevo León");

        playlist.mostrarTodas();

        playlist.mostrarActual();

        playlist.reproducirSiguiente();
        playlist.reproducirSiguiente();

        playlist.reproducirAnterior();

        playlist.eliminarCancionActual();
        playlist.mostrarActual();

        playlist.mostrarTodas();

        System.out.println("\n prueba modo aleatorio");
        playlist.modoAleatorio();
        playlist.modoAleatorio();
        playlist.modoAleatorio();
        playlist.modoAleatorio();
        playlist.modoAleatorio();
    }
}