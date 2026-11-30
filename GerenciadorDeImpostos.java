import java.util.ArrayList;
public class GerenciadorDeImpostos {
    interface Tributavel { double calcularTributo(); }
    static class ContaCorrente implements Tributavel {
        private String titular;private double saldo;
        ContaCorrente(String titular,double saldo){this.titular=titular;this.saldo=saldo;}
        void depositar(double valor){if(valor>0)saldo+=valor;}
        public double calcularTributo(){return saldo*.01;}
    }
    static class SeguroDeVida implements Tributavel {
        private String segurado;private double valorMensal;
        SeguroDeVida(String segurado,double valorMensal){this.segurado=segurado;this.valorMensal=valorMensal;}
        public double calcularTributo(){return 42.0;}
    }
    static class Gerenciador {
        private ArrayList<Tributavel> itens=new ArrayList<>();
        void adicionar(Tributavel t){itens.add(t);}
        double getTotal(){double total=0;for(Tributavel item:itens)total+=item.calcularTributo();return total;}
    }
    public static void main(String[] args){Gerenciador g=new Gerenciador();g.adicionar(new ContaCorrente("Ana",10000));g.adicionar(new ContaCorrente("Beto",2500));g.adicionar(new SeguroDeVida("Caio",120));System.out.printf("Total de tributos: R$ %.2f%n",g.getTotal());}
}
