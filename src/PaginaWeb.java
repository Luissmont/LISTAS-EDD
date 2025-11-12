import java.util.Date;

class PaginaWeb {
    String url;
    String titulo;
    Date fechaVisita;
    PaginaWeb anterior;
    PaginaWeb siguiente;

    public PaginaWeb(String url, String titulo) {
        this.url = url;
        this.titulo = titulo;
        this.fechaVisita = new Date();
        this.anterior = null;
        this.siguiente = null;
    }

    public String getUrl() {
        return url;
    }

    @Override
    public String toString() {
        return "[" + titulo + "] - " + url + " (" + fechaVisita.toString() + ")";
    }
}