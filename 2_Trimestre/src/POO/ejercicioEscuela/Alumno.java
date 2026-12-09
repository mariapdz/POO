package POO.ejercicioEscuela;

public class Alumno {


    //empezamos con los atributos
    private String nombre;
    private String dni;
    private int edad;
    private int curso;



    //MÉTODO CONSTRUCTOR ES SUUUUUUUUUUUUUUUUUUUUUUPER IMPORTANTE
    public Alumno(String nombre, String dni, int edad, int curso) {
        this.nombre = nombre;
        this.dni = dni;
        this.edad = edad;
        this.curso = curso;
    }



    //MÉTODOS DE LAS PROPIEDADES
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getCurso() {
        return curso;
    }

    public void setCurso(int curso) {
        this.curso = curso;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }




    //TO STRING -----> IMPRIMIR UN OBJETO
    @Override
    public String toString() {
        return "Alumno{" +
                "nombre='" + nombre + '\'' +
                ", dni='" + dni + '\'' +
                ", edad=" + edad +
                ", curso=" + curso +
                '}';
    }
}
