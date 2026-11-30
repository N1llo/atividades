public class ContaPoupanca {
    private double saldo;
    public static final double TAXA_RENDIMENTO=0.005;
    public ContaPoupanca(double saldo){this.saldo=saldo;}
    public void renderJuros(){saldo+=saldo*TAXA_RENDIMENTO;}
    public double getSaldo(){return saldo;}
    public static void main(String[] args){ContaPoupanca a=new ContaPoupanca(1000),b=new ContaPoupanca(2500);a.renderJuros();b.renderJuros();System.out.printf("A: R$ %.2f%nB: R$ %.2f%n",a.getSaldo(),b.getSaldo());}
}
