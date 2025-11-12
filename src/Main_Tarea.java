public class Main_Tarea {
    public static void main(String[] args) {
        ListaTareas gestor = new ListaTareas();

        gestor.agregarTarea(new Tarea("Hacer compras", "alta"));
        gestor.agregarTarea(new Tarea("Estudiar Java", "alta"));
        gestor.agregarTarea(new Tarea("Lavar platos", "baja"));
        gestor.agregarTarea(new Tarea("Llamar a Malaga", "media"));

        gestor.mostrarTodas();

        gestor.mostrarAltas();

        gestor.buscarTarea("Estudiar Java");
        gestor.buscarTarea("Pasear al perro");

        gestor.marcarComoCompletada("Lavar platos");

        gestor.mostrarTodas();
    }
}