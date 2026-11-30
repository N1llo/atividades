import java.util.ArrayList;

public class Heranca_Produtos {
    static abstract class Produto {
        protected String nome;
        protected double precoBase;
        protected Produto(String nome, double precoBase) { this.nome = nome; this.precoBase = precoBase; }
        public String getNome() { return nome; }
        public abstract double calcularPreco();
        public final void exibir() { System.out.printf("%s: R$ %.2f%n", nome, calcularPreco()); }
    }
    static abstract class Alimenticio extends Produto {
        protected Alimenticio(String nome, double preco) { super(nome, preco); }
        @Override public double calcularPreco() { return precoBase * 1.08; } // impostos/despesas ilustrativos
    }
    static class Limpeza extends Produto {
        public Limpeza(String nome, double preco) { super(nome, preco); }
        @Override public double calcularPreco() { return precoBase * 1.15; }
    }
    static final class Pao extends Alimenticio {
        public Pao(double preco) { super("Pão", preco); }
    }
    static final class Macarrao extends Alimenticio {
        public Macarrao(double preco) { super("Macarrão", preco); }
    }
    public static void main(String[] args) {
        ArrayList<Produto> produtos = new ArrayList<>();
        produtos.add(new Pao(8.50)); produtos.add(new Macarrao(6.20));
        produtos.add(new Limpeza("Detergente", 4.75));
        for (Produto p : produtos) p.exibir();
    }
}
