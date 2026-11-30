import java.util.ArrayList;
import java.util.Scanner;

public class Heranca_Funcionarios {
    static class Funcionario {
        protected String nome, cargo;
        protected double salario;
        protected int numDependentes;
        public Funcionario(String n, String c, double s, int d) { nome=n; cargo=c; salario=s; numDependentes=d; }
        public double calculaAcrescimo() { return salario * 0.01 * numDependentes; }
        public void informa() { System.out.printf("%s | %s | salário R$ %.2f | dependentes %d%n", nome,cargo,salario,numDependentes); }
        public String getNome() { return nome; }
        public double getSalario() { return salario; }
    }
    static class Gerente extends Funcionario {
        private double bonus;
        public Gerente(String n, String c, double s, int d, double b) { super(n,c,s,d); bonus=b; }
        @Override public double calculaAcrescimo() { return super.calculaAcrescimo() + bonus; }
        @Override public void informa() { super.informa(); System.out.printf("  bônus R$ %.2f%n", bonus); }
    }
    static final class Estagiario extends Funcionario {
        public Estagiario(String n, double s) { super(n,"Estagiário",s,0); }
        @Override public double calculaAcrescimo() { return 0; }
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        ArrayList<Funcionario> equipe = new ArrayList<>();
        boolean executando = true;
        while (executando) {
            System.out.println("1 Cadastrar funcionário | 2 Gerente | 3 Estagiário | 4 Listar e calcular acréscimos | 0 Sair");
            int op = Integer.parseInt(in.nextLine());
            switch (op) {
                case 1 -> { System.out.print("Nome, cargo, salário, dependentes: "); String n=in.nextLine(), c=in.nextLine(); double s=Double.parseDouble(in.nextLine()); int d=Integer.parseInt(in.nextLine()); equipe.add(new Funcionario(n,c,s,d)); }
                case 2 -> { System.out.print("Nome, salário, dependentes, bônus: "); String n=in.nextLine(); double s=Double.parseDouble(in.nextLine()); int d=Integer.parseInt(in.nextLine()); double b=Double.parseDouble(in.nextLine()); equipe.add(new Gerente(n,"Gerente",s,d,b)); }
                case 3 -> { System.out.print("Nome e salário: "); String n=in.nextLine(); double s=Double.parseDouble(in.nextLine()); equipe.add(new Estagiario(n,s)); }
                case 4 -> { if (equipe.isEmpty()) System.out.println("Nenhum funcionário cadastrado."); for (Funcionario f:equipe) { f.informa(); System.out.printf("  acréscimo R$ %.2f%n", f.calculaAcrescimo()); } }
                case 0 -> executando=false;
                default -> System.out.println("Opção inválida.");
            }
        }
        in.close();
    }
}
