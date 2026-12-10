package Taller;

import java.util.ArrayList;
import java.util.List;

public class Concesionario {
    private  String nombre;
    private String direccion;
    private List<Coche> coches = new ArrayList<>();





    public Concesionario(String nombre, String direccion) {
        this.nombre = nombre;
        this.direccion = direccion;
    }





    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public List<Coche> getCoches() {
        return coches;
    }

    public void setCoches(List<Coche> coches) {
        this.coches = coches;
    }






    @Override
    public String toString() {
        return "Concesionario{" +
                "nombre='" + nombre + '\'' +
                ", direccion='" + direccion + '\'' +
                ", coches=" + coches +
                '}';
    }



    public boolean agregarCoche(Coche c){
        return this.coches.add(c);
    }

    public boolean sacarCoche(Coche c){
        return this.coches.remove(c);
    }
}
