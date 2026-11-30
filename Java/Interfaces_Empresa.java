import java.util.ArrayList;
import java.util.Scanner;

public class Interfaces_Empresa {
    interface Autenticavel { int TENTATIVAS_MAXIMAS=3; boolean autentica(String senha); }
    interface Tributavel { double calcularTributo(); }
    static class Funcionario implements Tributavel {
        protected String nome, cargo;
        protected double salario;
        protected int dependentes;
        Funcionario(String n,String c,double s,int d){nome=n;cargo=c;salario=s;dependentes=d;}
        public double calculaAcrescimo(){return salario*0.01*dependentes;}
        public void reajustar(double percentual){salario+=salario*percentual/100;}
        public double calcularTributo(){return salario*0.11;}
        public String getNome(){return nome;}
        public void informa(){System.out.printf("%s (%s): R$ %.2f%n",nome,cargo,salario);}
    }
    static class Gerente extends Funcionario implements Autenticavel {
        private final String senha;
        private double bonus;
        Gerente(String n,double s,int d,double b,String senha){super(n,"Gerente",s,d);this.bonus=b;this.senha=senha;}
        public boolean autentica(String tentativa){return senha.equals(tentativa);}
        @Override public double calculaAcrescimo(){return super.calculaAcrescimo()+bonus;}
        @Override public void informa(){super.informa();System.out.printf("  bônus R$ %.2f%n",bonus);}
    }
    static final class Estagiario extends Funcionario {
        Estagiario(String n,double s){super(n,"Estagiário",s,0);}
        @Override public double calculaAcrescimo(){return 0;}
        @Override public double calcularTributo(){return 0;}
    }
    static class Empresa {
        private final String nome;
        private final ArrayList<Funcionario> funcionarios=new ArrayList<>();
        Empresa(String nome){this.nome=nome;}
        void contratar(Funcionario f){funcionarios.add(f);}
        double totalTributos(){double total=0;for(Funcionario f:funcionarios)total+=f.calcularTributo();return total;}
        void reajustarSalarios(double percentual){for(Funcionario f:funcionarios)f.reajustar(percentual);}
        void listar(){System.out.println("Empresa "+nome);if(funcionarios.isEmpty())System.out.println("Nenhum funcionário cadastrado.");for(Funcionario f:funcionarios)f.informa();}
    }
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        Empresa empresa=new Empresa("Exemplo Ltda.");
        Gerente gerente=new Gerente("Marina",8000,2,500,"java123");
        empresa.contratar(gerente);
        empresa.contratar(new Funcionario("Caio","Analista",4500,1));
        empresa.contratar(new Estagiario("Lia",1600));
        boolean executando=true;
        int tentativasFalhas=0;
        boolean areaBloqueada=false;
        while(executando){
            System.out.println("1 Listar | 2 Área do gerente (reajustar) | 3 Total de tributos | 4 Cadastrar funcionário | 0 Sair");
            String op=in.nextLine();
            switch(op){
                case "1" -> empresa.listar();
                case "2" -> {
                    if(areaBloqueada){System.out.println("Área bloqueada após três tentativas.");break;}
                    System.out.print("Nome do gerente: ");String nome=in.nextLine();
                    System.out.print("Senha: ");String senha=in.nextLine();
                    if(!gerente.getNome().equals(nome)){System.out.println("Gerente não encontrado.");break;}
                    boolean liberado=false;
                    while(tentativasFalhas<Autenticavel.TENTATIVAS_MAXIMAS){
                        if(gerente.autentica(senha)){liberado=true;break;}
                        tentativasFalhas++;
                        System.out.println("Senha incorreta ("+tentativasFalhas+"/"+Autenticavel.TENTATIVAS_MAXIMAS+").");
                        if(tentativasFalhas<Autenticavel.TENTATIVAS_MAXIMAS){System.out.print("Tente novamente: ");senha=in.nextLine();}
                    }
                    if(liberado){System.out.print("Percentual de reajuste: ");double p=Double.parseDouble(in.nextLine());empresa.reajustarSalarios(p);System.out.println("Reajuste aplicado.");}
                    else {areaBloqueada=true;System.out.println("Área bloqueada após três tentativas.");}
                }
                case "3" -> System.out.printf("Total de tributos: R$ %.2f%n",empresa.totalTributos());
                case "4" -> {
                    System.out.print("Tipo (1 funcionário, 2 gerente, 3 estagiário): ");String tipo=in.nextLine();
                    System.out.print("Nome: ");String nome=in.nextLine();
                    System.out.print("Salário: ");double salario=Double.parseDouble(in.nextLine());
                    if(tipo.equals("1")){
                        System.out.print("Cargo: ");String cargo=in.nextLine();
                        System.out.print("Número de dependentes: ");int dep=Integer.parseInt(in.nextLine());
                        empresa.contratar(new Funcionario(nome,cargo,salario,dep));
                    } else if(tipo.equals("2")){
                        System.out.print("Número de dependentes, bônus e senha: ");int dep=Integer.parseInt(in.nextLine());double bonus=Double.parseDouble(in.nextLine());String senha=in.nextLine();
                        empresa.contratar(new Gerente(nome,salario,dep,bonus,senha));
                    } else if(tipo.equals("3")) empresa.contratar(new Estagiario(nome,salario));
                    else System.out.println("Tipo inválido.");
                }
                case "0" -> executando=false;
                default -> System.out.println("Opção inválida.");
            }
        }
        in.close();
    }
}
