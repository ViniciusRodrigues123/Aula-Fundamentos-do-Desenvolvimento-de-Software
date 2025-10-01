package DevSoft;

public class Main {
    public static void main(String[] args) {
        System.out.println("--------------------------------------------");
        System.out.println("OBJETO 1");
        Cadeira c1 = new Cadeira();
        c1.material = "Compactor 07";
        c1.cor = "Azul";
        c1.altura = 0.5f;
        c1.possuiRodas = true;
        c1.status();
        c1.mover();
    }
}