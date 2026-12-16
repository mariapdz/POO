package Bar;

import java.util.Scanner;

public class barsito {

    public static int op = 0;
    public static Scanner sc = new Scanner(System.in);

    //variables de platos
    public static Plato plato1 = new Plato("Pizza", 8.90);
    public static Plato plato2 = new Plato("Hamburguesa", 5.90);
    public static Plato plato3 = new Plato("Perro Caliente", 5);
    public static Plato plato4 = new Plato("Sopa", 5.99);
    public static Plato plato5 = new Plato("Pasta", 12.80);

    public static Cliente cliente = new Cliente();
    public static Pedido pedido = new Pedido();

    public static void main(String[] args) {

        while (menu()!=4){
            if(op==1){
                crearCliente();
            }

            else if(op==2){
                crearPedido();
                cliente.setPedido(pedido);
            }

            else if(op==3){
                System.out.println(pedido.precioTotal());
            }

            else{
                System.out.println("Pulsa solo del 1 al 4");
            }
        }
        System.out.println("Gracias, vuelva pronto!!!");
    }

    private static void crearCliente() {

        System.out.println("Nombre: ");
        String nom = sc.nextLine();
        System.out.println("Edad: ");
        int edad = sc.nextInt();

        System.out.println("Datos: ");
        System.out.println("Usted se llama "+nom+" y tiene "+edad);
    }

    private static void crearPedido() {
        muestraPlatos();
        boolean mas = false;

        do{
            System.out.println("Selecciona el número del plato: ");
            int num = sc.nextInt(); sc.nextLine();
            if(num==1){pedido.agregarPlato(plato1);}
            if(num==2){pedido.agregarPlato(plato2);}
            if(num==3){pedido.agregarPlato(plato3);}
            if(num==4){pedido.agregarPlato(plato4);}
            if(num==5){pedido.agregarPlato(plato5);}

            System.out.println("Desea algún plato más? si/no: ");
            if(sc.nextLine().equals("si")){mas=true;}
            else{mas=false;}

        }while(mas);{}
    }


    public static int menu(){
        System.out.println("1) Crear un cliente");
        System.out.println("2) Crear un pedido");
        System.out.println("3) Mostrar cuenta");
        System.out.println("4) Salir");
        System.out.println("Opción: ");
        op = sc.nextInt();
        sc.nextLine();
        return op;
    }

    public static void muestraPlatos(){
        System.out.println("Platos disponibles: ");
        System.out.println("1) Pizza          "+plato1.getPrecio());
        System.out.println("2) Hamburguesa    "+plato2.getPrecio());
        System.out.println("3) Perro caliente "+plato3.getPrecio());
        System.out.println("4) Sopa           "+plato4.getPrecio());
        System.out.println("5) Pasta          "+plato5.getPrecio());
    }
}
