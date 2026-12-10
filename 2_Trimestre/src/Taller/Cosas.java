package Taller;

public class Cosas {
    public static void main(String[] args) {
        Concesionario consecionario1 = new Concesionario("Audi", "Av. Carolina");


        Motor motor1 = new Motor(450, 16);
        Carroceria carroceria1 = new Carroceria("azul", "Audi");

        Motor motor2 = new Motor(300, 12);
        Carroceria carroceria2 = new Carroceria("verde", "Ford");

        Motor motor3 = new Motor(650, 17);
        Carroceria carroceria3 = new Carroceria("negro", "Mustang");





        Coche carro1 = new Coche("Nick", motor1, carroceria1);

        Coche carro2 = new Coche("Charlie", motor2, carroceria2);

        Coche carro3 = new Coche("Max", motor3, carroceria3);

        CuatroPorCuatro carro4 = new CuatroPorCuatro("Cañón", motor3, carroceria3, 1, true);

        System.out.println("BUENASSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSS");
        consecionario1.agregarCoche(carro1);
        consecionario1.agregarCoche(carro2);
        consecionario1.agregarCoche(carro3);
        consecionario1.agregarCoche(carro4);

        for (Coche carritos: consecionario1.getCoches()){
            System.out.println(carritos);
            System.out.println();
        }
    }
}
