package EjercicioHormiga;

public class cosas {

    public static void main(String[] args) {
        Hormiga h1 = new Hormiga(10);

        while (h1.getVida() > 0) {

            if (h1.getVida() > 0) {
                h1.darComida(1);
                System.out.println("Le diste de comer al bichillo, ahora tiene ---> "+ h1);
            }

            if (h1.getVida() > 0) {
                h1.pisar(1);
                System.out.println("QUE HACES PISANDOLOOO, ahora tiene ---> "+h1);
            }

            if (h1.getVida() > 0) {
                h1.echarAgua(1);
                System.out.println("VAS A AHOGAR AL BICHILLOOOOO, ahora tiene ---> "+h1);
            }

            if (h1.getVida() > 0) {
                h1.jugar(1);
                System.out.println("QUE HACES ECHANDOLE AGUA, ahora tiene ---> "+h1);
            }

            if (h1.getVida() > 0) {
                h1.pisar(1);
                System.out.println("QUE HACES PISANDOLOOO, ahora tiene ---> "+h1);
            }

            if (h1.getVida() > 0) {
                h1.pisar(1);
                System.out.println("QUE HACES PISANDOLOOO, ahora tiene ---> "+h1);
            }

            else {
                System.out.println("Parece ser que el bichillo se murió");
            }
        }

    }
}