package EjercicioAvatar;

public class Pandora {
    public static void main(String[] args) {
        Avatar XJacob = new Avatar("Jacob", 25, 3.70, "Omatikaya");
        Humano ZJacob = new Humano("Jacob", 30);

        XJacob.setHumano(ZJacob);

        System.out.println("Lista de Roles: ");
        System.out.println(XJacob.getRoles());
        XJacob.asignaRol(0);
        System.out.println(XJacob);
    }
}
