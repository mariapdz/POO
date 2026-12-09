package POO.ejercicioEscuela;

import POO.ejercicioEscuela.Alumno;

public class Secretaria{
    public static void main(String[] args) {

        Alumno alumnoA = new Alumno("Eusebio", "48974584589", 67, 1);
        alumnoA.setEdad(87);
        System.out.println(alumnoA);



        Alumno alumnoB = new Alumno("Maria del Carmen", "8374032847", 45, 2);
        System.out.println(alumnoB);


        Util.maximoAlumnos = 200;

    }
}
