import java.util.ArrayList;

public class Profesor extends Persona {
    private ArrayList<Materia> materias;

    public Profesor(String id, String nombre, int edad) {
        super(id, nombre, edad, "Profesor");
        this.materias = new ArrayList<>();
    }

    // Agregar materia
    public void agregarMateria(Materia materia) {
        materias.add(materia);
    }

    // Mostrar materias
    public void mostrarMaterias() {
        System.out.println("Profesor: " + getNombre());
        System.out.println("Materias:");
        for (Materia m : materias) {
            System.out.println("- " + m.getNombreMateria());
        }
    }
}