package EjercicioAvatar;

//Relación de Herencia
public class Avatar extends Navy{

    //Relación de Composición
    private Humano humano;

    public Avatar(String nombre, int edad, double altura, String tribu) {
        super(nombre, edad, altura, tribu);
    }

    public Humano getHumano() {
        return humano;
    }

    public void setHumano(Humano humano) {
        this.humano = humano;
    }


    //to string
    @Override
    public String toString() {
        return "Avatar{" +
                "humano=" + humano +
                '}';
    }
}
