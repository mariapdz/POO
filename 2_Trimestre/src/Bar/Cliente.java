package Bar;

//Hereda de persona y se compone de un objeto pedido
public class Cliente extends Persona{

    //comp
    private Pedido pedido;


    //Constructor
    public Cliente(String nombre, int edad) {
        super(nombre, edad);
    }
    public Cliente(){}


    //Set y get
    public Pedido getPedido() {
        return pedido;
    }

    public void setPedido(Pedido pedido) {
        this.pedido = pedido;
    }



    //To string
    @Override
    public String toString() {
        return "Cliente{" + '\'' +
                "nombre=" + getNombre()+ '\'' +
                "edad=" + getEdad()+ '\'' +
                "pedido=" + pedido+ '\'' +
                '}';
    }
}
