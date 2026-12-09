package POO.ejercicioEscuela;

import java.util.List;

public class Escuela {


    //relacion agregar
    private String nombre;
    private List<Alumno> matriculados;


    //constructor
    public Escuela(String nombre) {
        this.nombre = nombre;
    }


    //get y set
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public List<Alumno> getMatriculados() {
        return matriculados;
    }

    public void setMatriculados(List<Alumno> matriculados) {
        this.matriculados = matriculados;
    }


    //to string
    @Override
    public String toString() {
        return "Escuela{" +
                "nombre='" + nombre + '\'' +
                ", matriculados=" + matriculados +
                '}';
    }


    //metodo de insertar
    public boolean insertarAlumno(Alumno nuevo) {
        return this.matriculados.add(nuevo);

    }

    //metodo remover
    public boolean borrarAlumno(Alumno nuevo) {
        return this.matriculados.remove(nuevo);

    }
}