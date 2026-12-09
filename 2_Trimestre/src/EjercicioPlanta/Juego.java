package EjercicioPlanta;

public class Juego {

        public static void main(String[] args) {
            Cheli cheli = new Cheli(15);
            System.out.println(cheli);

            while (cheli.getVida()>0) {

                if (cheli.getVida()>0) {
                    cheli.escupir(1);
                    System.out.println("Le escupieron -> " + cheli);
                }


                if (cheli.getVida()>0) {
                    cheli.tirarColillas(1);
                    System.out.println("Le tiraron colillas -> " + cheli);
                }

                if (cheli.getVida()>0) {
                    cheli.regar(1);
                    System.out.println("La regaron -> " + cheli);
                }

                if (cheli.getVida()>0) {
                    cheli.abonar(1);
                    System.out.println("La abonaron -> " + cheli);
                }

                if (cheli.getVida()>0) {
                    cheli.escupir(1);
                    System.out.println("Le escupieron -> " + cheli);
                }

                    cheli.escupir(1);
                    System.out.println("Le escupieron -> " + cheli);

            }

            System.out.println("La planta Cheli murió de depresión");
        }
    }



