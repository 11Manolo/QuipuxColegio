import java.util.ArrayList;

public class Estudiante extends Persona {
    private ArrayList<Tarea> tareas;

    public Estudiante(String id, String nombre, int edad) {
        super(id, nombre, edad, "Estudiante");
        this.tareas = new ArrayList<>();
    }

    public void agregarTarea(Tarea tarea) {
        tareas.add(tarea);
    }

    public void mostrarTareas() {
        System.out.println("Estudiante: " + getNombre());
        if (tareas.isEmpty()) {
            System.out.println("No tiene tareas asignadas.");
        } else {
            System.out.println("Tareas asignadas:");
            for (Tarea t : tareas) {
                System.out.println("- " + t);
            }
        }
    }
}
