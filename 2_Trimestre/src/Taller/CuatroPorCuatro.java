package Taller;

public class CuatroPorCuatro extends Coche {
    private int radioRueda;
    private boolean pickup;




    public CuatroPorCuatro(String nombre, Motor motor, Carroceria carroceria, int radioRueda, boolean pickup) {
        super(nombre, motor, carroceria); //esto es de coche
        this.radioRueda = radioRueda;
        this.pickup = pickup;
    }





    public boolean isPickup() {
        return pickup;
    }

    public void setPickup(boolean pickup) {
        this.pickup = pickup;
    }

    public int getRadioRueda() {
        return radioRueda;
    }

    public void setRadioRueda(int radioRueda) {
        this.radioRueda = radioRueda;
    }




    @Override
    public String toString() {
        return "\n" + "4x4: " + "\n"+
                "Nombre=" + super.getNombre() + "\n"+
                ", Motor=" + super.getMotor() + "\n"+
                "Carrocería=" + super.getCarroceria() + "\n"+
                ", Matrícula=" + super.getMatricula() + "\n"+
                "Radio Rueda=" + radioRueda + "\n"+
                ", pickup=" + pickup + "\n";
    }
}
