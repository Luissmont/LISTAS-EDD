import java.util.Date;

class HistorialNavegacion {
    private PaginaWeb primera;
    private PaginaWeb actual;
    private int maxHistorial = 10;
    private int tamano = 0;

    public HistorialNavegacion() {
        this.primera = null;
        this.actual = null;
    }

    public void agregarPagina(String url, String titulo) {
        PaginaWeb nuevaPagina = new PaginaWeb(url, titulo);

        if (primera == null) {
            primera = nuevaPagina;
            actual = nuevaPagina;
        } else {
            nuevaPagina.anterior = actual;
            actual.siguiente = nuevaPagina;
            actual = nuevaPagina;


            actual.siguiente = null;
        }

        tamano++;
        System.out.println("Visitando: " + nuevaPagina.getUrl());
        limitarHistorial();
    }

    public boolean navegarAtras() {
        if (actual != null && actual.anterior != null) {
            actual = actual.anterior;
            System.out.println("< Volviendo a: " + actual.getUrl());
            return true;
        }
        System.out.println("No hay historial hacia atras.");
        return false;
    }

    public boolean navegarAdelante() {
        if (actual != null && actual.siguiente != null) {
            actual = actual.siguiente;
            System.out.println("> Avanzando a: " + actual.getUrl());
            return true;
        }
        System.out.println("No hay historial hacia adelante.");
        return false;
    }

    public void mostrarHistorial() {
        if (primera == null) {
            System.out.println("\n Historial Vacio ");
            return;
        }

        System.out.println("\n Historial Completo (Total: " + tamano + ")");
        PaginaWeb temp = primera;
        int i = 1;
        while (temp != null) {
            String indicador = (temp == actual) ? " <- ACTUAL" : "";
            System.out.println(i++ + ". " + temp + indicador);
            temp = temp.siguiente;
        }
    }

    public PaginaWeb buscarPagina(String url) {
        PaginaWeb temp = primera;
        while (temp != null) {
            if (temp.getUrl().equalsIgnoreCase(url)) {
                System.out.println("Pagina encontrada: " + temp);
                return temp;
            }
            temp = temp.siguiente;
        }
        System.out.println("Pagina con URL '" + url + "' no encontrada.");
        return null;
    }

    public void limpiarHistorial() {
        primera = null;
        actual = null;
        tamano = 0;
        System.out.println("\n Historial Completamente Limpio ");
    }

    private void limitarHistorial() {
        while (tamano > maxHistorial) {
            if (primera != null) {
                System.out.println("AtencióN: Limite de 10 alcanzado. Eliminando mas antigua: " + primera.getUrl());
                primera = primera.siguiente;
                if (primera != null) {
                    primera.anterior = null;
                }
                tamano--;
            }
        }
    }
}