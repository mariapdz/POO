package EjercicioHormiga;

public class Hormiga {

    //propiedad
    private int vida;


    //Metodo constructor
    public Hormiga(int vida) {
        this.vida = vida;
    }


    //Get y Set
    public int getVida() {
        return vida;
    }

    public void setVida(int vida) {
        this.vida = vida;
    }


    //Métodos
    public void darComida (int n){
        if (vida>=0){
            this.vida = vida+(n*2);
        } else{
            System.out.println("No puede comer porque ya murió");
        }
    }

    public void pisar (int n){
        if (vida>=0){
            this.vida = vida-(n*4);
        }else{
            System.out.println("Como vas a pisar a un bicho muerto...");
        }
    }

    public void echarAgua (int n){
        if (vida>=0){
            this.vida = vida-(n*2);
        }else{
            System.out.println("Como le vas a echar agua a un bichillo muerto...");
        }
    }

    public void jugar (int n) {
        if (vida >= 0) {
            this.vida = vida+(n*4);
        } else {
            System.out.println("No puedes jugar con la hormiga lo siento, malas noticias...");
        }
    }


    //To String
    @Override
    public String toString() {
        return "cosas{" +
                "vida=" + vida +
                '}';
    }

}
