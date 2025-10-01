package DevSoft;

public class Cadeira {

    String material;
    String cor;
    float altura;
    boolean possuiRodas;

    public void status() {
        System.out.println("Material " + this.material);
        System.out.println("Uma cadeira de cor " + this.cor);
        System.out.println("Uma altura " + this.altura);
        System.out.println("Tem rodinhas ? " + this.possuiRodas);
    }

    public void mover(){
        if (this.possuiRodas == true) {
            System.out.println("Não posso me mover, pois não tenho rodas!");
        } else {
            System.out.println("Estou me movendo, pois tenho rodas!");
        }
    }
    public void colocarRodinha() {this.possuiRodas = true;}
    public void tirarRodinha() {this.possuiRodas = false;}
}
