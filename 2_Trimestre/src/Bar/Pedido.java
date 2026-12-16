package Bar;

import java.util.ArrayList;
import java.util.List;

//Agregación tiene lista de platos
public class Pedido {

    private List<Plato> platos = new ArrayList<>();

    public Pedido(){
    }

    public void agregarPlato(Plato plato){
        platos.add(plato);
    }

    public List<Plato> getPlatos() {
        return platos;
    }


    public double precioTotal(){
        double total = 0;
        for(Plato plato : platos){
            total += plato.getPrecio();
        }
        return total;
    }



    @Override
    public String toString() {
        return "Pedido{" +
                "platos=" + platos +
                '}';
    }

}
