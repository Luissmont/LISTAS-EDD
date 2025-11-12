import java.util.LinkedList;
import java.util.List;

class ListaTareas {
    private List<Tarea> lista;

    public ListaTareas() {
        this.lista = new LinkedList<>();
    }

    public void agregarTarea(Tarea tarea) {
        if (tarea != null) {
            lista.add(tarea);
            System.out.println("Tarea agregada: " + tarea.getDescripcion());
        }
    }

    public boolean marcarComoCompletada(String descripcion) {
        for (Tarea t : lista) {
            if (t.getDescripcion().equalsIgnoreCase(descripcion)) {
                lista.remove(t);
                System.out.println("Tarea completada y eliminada: " + descripcion);
                return true;
            }
        }
        System.out.println("error Tarea '" + descripcion + "' no encontrada.");
        return false;
    }

    public void mostrarTodas() {
        if (lista.isEmpty()) {
            System.out.println("No hay tareas pendientes.");
            return;
        }
        System.out.println("\n Tareas Pendientes ");
        for (Tarea t : lista) {
            System.out.println(t);
        }
    }

    public Tarea buscarTarea(String descripcion) {
        for (Tarea t : lista) {
            if (t.getDescripcion().equalsIgnoreCase(descripcion)) {
                System.out.println("Tarea encontrada: " + t);
                return t;
            }
        }
        System.out.println("Tarea '" + descripcion + "' no encontrada.");
        return null;
    }

    public void mostrarAltas() {
        boolean encontradas = false;
        System.out.println("\n Tareas de Alta Prioridad ");
        for (Tarea t : lista) {
            if (t.getPrioridad().equalsIgnoreCase("alta")) {
                System.out.println(t);
                encontradas = true;
            }
        }
        if (!encontradas) {
            System.out.println("No hay tareas de alta prioridad.");
        }
    }
}