public class Caneta {
    private final String cor;
    private final double ponta;
    private boolean tampada;

    public Caneta(String cor, double ponta, boolean tampada) {
        this.cor = cor;
        this.ponta = ponta;
        this.tampada = tampada;
    }

    public void status() {
        System.out.printf("Caneta %s, ponta %.1f, %s%n", cor, ponta,
                tampada ? "tampada" : "destampada");
    }

    public void tampar() { tampada = true; }
    public void destampar() { tampada = false; }

    public void escrever() {
        System.out.println(tampada ? "Não é possível escrever: caneta tampada."
                : "Escrevendo com a caneta " + cor + ".");
    }

    public static void main(String[] args) {
        Caneta caneta1 = new Caneta("azul", 0.7, true);
        Caneta caneta2 = new Caneta("vermelha", 0.5, false);
        caneta1.status(); caneta1.escrever();
        caneta2.status(); caneta2.escrever();
    }
}
