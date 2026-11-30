import java.util.ArrayList;

public class Interfaces_Veiculos {
    interface Terrestre { void andar(); }
    interface Aquatico { void navegar(); }
    interface Aereo { void voar(); }
    static abstract class Veiculo {
        protected String modelo;
        protected int velocidadeMaxima;
        protected Veiculo(String modelo, int velocidadeMaxima) { this.modelo=modelo; this.velocidadeMaxima=velocidadeMaxima; }
        public String getModelo() { return modelo; }
    }
    static class Carro extends Veiculo implements Terrestre {
        Carro(String m,int v){super(m,v);} public void andar(){System.out.println(modelo+" andando na estrada.");}
    }
    static class CarroAnfibio extends Veiculo implements Terrestre, Aquatico {
        CarroAnfibio(String m,int v){super(m,v);} public void andar(){System.out.println(modelo+" andando na estrada.");} public void navegar(){System.out.println(modelo+" navegando.");}
    }
    static class Barco extends Veiculo implements Aquatico {
        Barco(String m,int v){super(m,v);} public void navegar(){System.out.println(modelo+" navegando.");}
    }
    static class Hidroaviao extends Veiculo implements Aquatico, Aereo {
        Hidroaviao(String m,int v){super(m,v);} public void navegar(){System.out.println(modelo+" navegando.");} public void voar(){System.out.println(modelo+" voando.");}
    }
    public static void main(String[] args) {
        ArrayList<Aquatico> aquaticos = new ArrayList<>();
        aquaticos.add(new CarroAnfibio("Anfíbio",120)); aquaticos.add(new Barco(" veleiro",45)); aquaticos.add(new Hidroaviao("Hidroavião",260));
        for (Aquatico v : aquaticos) v.navegar();
        System.out.println("Na lista Aquatico cabem CarroAnfibio, Barco e Hidroaviao.");
    }
}
