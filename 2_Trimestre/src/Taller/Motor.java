package Taller;

public class Motor {
    int cv;
    int cilindros;

    public Motor(int cv, int cilindros) {
        this.cv = cv;
        this.cilindros = cilindros;
    }





    public int getCv() {
        return cv;
    }

    public void setCv(int cv) {
        this.cv = cv;
    }

    public int getCilindros() {
        return cilindros;
    }

    public void setCilindros(int cilindros) {
        this.cilindros = cilindros;
    }





    @Override
    public String toString() {
        return "Motor{" +
                "cv=" + cv +
                ", cilindros=" + cilindros +
                '}';
    }
}
