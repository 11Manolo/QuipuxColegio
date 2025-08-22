public class Main {
    public static void main(String[] args) {
        Profesor profe1 = new Profesor("101", "Carlos", 40);
        Profesor profe2 = new Profesor("102", "Laura", 35);

        profe1.agregarMateria(new Materia("Matemáticas"));
        profe1.agregarMateria(new Materia("Física"));

        profe2.agregarMateria(new Materia("Inglés"));
        profe2.agregarMateria(new Materia("Historia"));

        System.out.println("=== Profesores ===");
        profe1.mostrarMaterias();
        System.out.println();
        profe2.mostrarMaterias();

        Estudiante est1 = new Estudiante("201", "Ana", 16);
        Estudiante est2 = new Estudiante("202", "Pedro", 17);

        est1.agregarTarea(new Tarea("Ejercicio 1", "Resolver 10 problemas de matemáticas"));
        est1.agregarTarea(new Tarea("Proyecto", "Preparar exposición de física"));

        est2.agregarTarea(new Tarea("Ensayo", "Escribir ensayo de historia"));
        est2.agregarTarea(new Tarea("Presentación", "Preparar diálogo en inglés"));

        System.out.println("\nEstudiantes");
        est1.mostrarTareas();
        System.out.println();
        est2.mostrarTareas();
    }
}