package EjercicioAvatar;

import java.util.List;

public class Navy {
    private String nombre;
    private int edad;
    private double altura;
    private String tribu;
    private String rol;
    private static final List<String> roles = List.of(new String[]{"Toruk Makto", "Guerrero", "Tsahik", "Recolector", "Cazador", "Jefe"});





    //CONSTRUCTOR
    public Navy(String nombre, int edad, double altura, String tribu) {
        this.nombre = nombre;
        this.edad = edad;
        this.altura = altura;
        this.tribu = tribu;
    }





    //GET Y SET

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    public String getTribu() {
        return tribu;
    }

    public void setTribu(String tribu) {
        this.tribu = tribu;
    }

    public String getRol() {
        return rol;
    }

    // Este metodo recibe desde el main la posición del rol que quiere y guarda en rol el String de ese rol
    public void asignaRol(int pos) {
        this.rol = roles.get(pos);
    }

    public List<String> getRoles() {
        return roles;
    }




    //TO STRING

    @Override
    public String toString() {
        return "Navy{" +
                "nombre='" + nombre + '\'' +
                ", edad=" + edad +
                ", altura=" + altura +
                ", tribu='" + tribu + '\'' +
                ", rol='" + rol + '\'' +
                '}';
    }
}
