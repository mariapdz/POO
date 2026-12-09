package POO.ejercicioEscuela;

public class Util {
    public static int maximoAlumnos = 100;

    public static int mediaEdad (int[] edades){
     int suma = 0;
        for (int edad : edades){
            suma += edad;
        }
        return (int)suma/edades.length;
    }



}
