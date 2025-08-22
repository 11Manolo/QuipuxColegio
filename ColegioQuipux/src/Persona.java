import java.util.ArrayList;

public class Persona {

    private String id;
    protected String nombre;
    protected Integer edad;
    protected String cargo;
    private int horas;


    public Persona(String id, String nombre, int edad, String cargo) {
        this.id = id;
        this.nombre = nombre;
        this.edad = edad;
        this.cargo = cargo;
    }

    public void MostrarDatos(){
        System.out.println("Nombre: "+ nombre );
        System.out.println("ID: "+ id );
        System.out.println("Edad: "+ edad );
        System.out.println("Cargo: "+ cargo );
    }
    public void AgregarHoras(int horas){
        this.horas=horas;
    }
    public void MostrarHoras(){
        if (cargo.equals("Profesor")){
            System.out.println("El " + cargo + " " + nombre + " , ID: " + id +  ",Ha trabajado "+horas+" horas." );
        }else{
            System.out.println("El " + cargo + " " + nombre + " , ID: " + id +  ",Ha estudiado "+horas+" horas." );
        }

    }
    public String getNombre(){
        return nombre;
    }

}
