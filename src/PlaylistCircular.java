import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class PlaylistCircular {
    private Cancion primera;
    private Cancion actual;
    private int tamano = 0;

    private List<Cancion> ordenAleatorio;
    private int indiceAleatorio = -1;

    public PlaylistCircular() {
        this.primera = null;
        this.actual = null;
        this.ordenAleatorio = new ArrayList<>();
    }

    public void agregarCancion(String titulo, String artista) {
        Cancion nuevaCancion = new Cancion(titulo, artista);

        if (primera == null) {
            primera = nuevaCancion;
            actual = nuevaCancion;
            nuevaCancion.siguiente = nuevaCancion;
            nuevaCancion.anterior = nuevaCancion;
        } else {
            Cancion ultima = primera.anterior;

            ultima.siguiente = nuevaCancion;
            nuevaCancion.anterior = ultima;
            nuevaCancion.siguiente = primera;
            primera.anterior = nuevaCancion;
        }

        tamano++;
        ordenAleatorio.add(nuevaCancion);
        System.out.println("Cancion agregada: " + nuevaCancion);
    }

    public void reproducirSiguiente() {
        if (actual != null) {
            actual = actual.siguiente;
            System.out.println("Reproduciendo siguiente: " + actual);
        } else {
            System.out.println("Playlist vacia.");
        }
    }

    public void reproducirAnterior() {
        if (actual != null) {
            actual = actual.anterior;
            System.out.println("Reproduciendo anterior: " + actual);
        } else {
            System.out.println("Playlist vacia.");
        }
    }

    public void eliminarCancionActual() {
        if (actual == null) {
            System.out.println("No hay cancio para eliminar.");
            return;
        }

        System.out.println("Eliminando: " + actual);

        ordenAleatorio.remove(actual);
        tamano--;

        if (tamano == 0) {
            primera = null;
            actual = null;
            return;
        }

        Cancion aEliminar = actual;
        aEliminar.anterior.siguiente = aEliminar.siguiente;
        aEliminar.siguiente.anterior = aEliminar.anterior;

        actual = aEliminar.siguiente;

        if (aEliminar == primera) {
            primera = actual;
        }
    }

    public void mostrarActual() {
        if (actual != null) {
            System.out.println(" Reproduciendo ahora: " + actual);
        } else {
            System.out.println("La playlist esta vacia.");
        }
    }

    public void mostrarTodas() {
        if (primera == null) {
            System.out.println("\nPlaylist Vacia ");
            return;
        }

        System.out.println("\nTodas las Canciones");
        Cancion actualIteracion = primera;
        do {
            System.out.println(actualIteracion);
            actualIteracion = actualIteracion.siguiente;
        } while (actualIteracion != primera);
    }

    public void modoAleatorio() {
        if (tamano == 0) {
            System.out.println("Playlist vacia. No se puede iniciar modo aleatorio.");
            return;
        }

        if (indiceAleatorio == -1 || indiceAleatorio >= ordenAleatorio.size()) {
            Collections.shuffle(ordenAleatorio);
            indiceAleatorio = 0;
            System.out.println("\nModo Aleatorio Iniciado/Reiniciado");
        }

        actual = ordenAleatorio.get(indiceAleatorio);
        System.out.println(" Aleatorio: " + actual);

        indiceAleatorio++;

        if (indiceAleatorio >= ordenAleatorio.size()) {
            System.out.println("Secuencia aleatoria completada.");
        }
    }
}