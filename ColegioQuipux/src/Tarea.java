public class Tarea {
    private String titulo;
    private String descripcion;
    public Tarea(String titulo, String descripcion) {
        this.titulo = titulo;
        this.descripcion = descripcion;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getDescripcion() {
        return descripcion;
    }


    public void EstadoTarea() {
        System.out.println(titulo + " - " + descripcion);
    }
    @Override
    public String toString() {
        return titulo + " - " + descripcion;
    }
}
