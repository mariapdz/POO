package EjercicioPlanta;

public class Cheli {

        // atributos
        private int vida;
        private int tristeza;
        private final int TOPE = 15;

        //método constructor
        public void Planta(int vida) {
            this.vida = vida;
            this.tristeza = TOPE - vida;
        }

    public Cheli(int vida) {
        this.vida = vida;
    }

    public int getVida() {
        return vida;
    }

    public void setVida(int vida) {
        this.vida = vida;
    }

    public int getTristeza() {
        return tristeza;
    }

    public void setTristeza(int tristeza) {
        this.tristeza = tristeza;
    }

    public int getTOPE() {
        return TOPE;
    }

    //métodos

        // Regarla: +2 de vida
        public void regar(int n) {
            if (vida > 0) {
                this.vida = vida + (n * 2);
                if (vida > TOPE) {
                    vida = TOPE;
                }
                this.tristeza = TOPE - vida;
            } else {
                System.out.println("No puede regarla porque ya murió");
            }
        }

        // Abonarla: +3 de vida
        public void abonar(int n) {
            if (vida > 0) {
                this.vida = vida + (n * 3);
                if (vida > TOPE) {
                    vida = TOPE;
                }
                this.tristeza = TOPE - vida;
            } else {
                System.out.println("No puede abonarla porque ya murió");
            }
        }

        // Tirar colillas de cigarro: -5 de vida (+5 de tristeza)
        public void tirarColillas(int n) {
            if (vida > 0) {
                this.vida = vida - (n * 5);
                if (vida < 0) {
                    vida = 0;
                }
                this.tristeza = TOPE - vida;
            } else {
                System.out.println("No puede tirarle colillas porque ya murió");
            }
        }

        // Escupirle: -7 de vida (+7 de tristeza)
        public void escupir(int n) {
            if (vida > 0) {
                this.vida = vida - (n * 7);
                if (vida < 0) {
                    vida = 0;
                }
                this.tristeza = TOPE - vida;
            } else {
                System.out.println("No puede escupirle porque ya murió");
            }
        }



    @Override
    public String toString() {
        return "Cheli{" +
                "vida=" + vida +
                ", tristeza=" + tristeza +
                ", TOPE=" + TOPE +
                '}';
    }
}






