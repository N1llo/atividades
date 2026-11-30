import java.util.ArrayList;
import java.util.Scanner;
public class Empresa_ArrayList {
    static class Funcionario {
        private String nome,cargo;private double salario;private int dependentes;
        Funcionario(String n,String c,double s,int d){nome=n;cargo=c;salario=s;dependentes=d;}
        String getNome(){return nome;}String getCargo(){return cargo;}double getSalario(){return salario;}
        double calculaAcrescimo(){return salario*.01*dependentes;}
        void informa(){System.out.printf("%s | %s | salário R$ %.2f | acréscimo R$ %.2f%n",nome,cargo,salario,calculaAcrescimo());}
    }
    static class Empresa {
        private String nome;private ArrayList<Funcionario> funcionarios=new ArrayList<>();
        Empresa(String nome){this.nome=nome;}
        void contratar(Funcionario f){funcionarios.add(f);}
        boolean demitir(String nome){return funcionarios.removeIf(f->f.getNome().equalsIgnoreCase(nome));}
        Funcionario maiorSalario(){Funcionario maior=null;for(Funcionario f:funcionarios)if(maior==null||f.getSalario()>maior.getSalario())maior=f;return maior;}
        ArrayList<Funcionario> buscarPorCargo(String cargo){ArrayList<Funcionario> achados=new ArrayList<>();for(Funcionario f:funcionarios)if(f.getCargo().equalsIgnoreCase(cargo))achados.add(f);return achados;}
        double folhaDePagamento(){double soma=0;for(Funcionario f:funcionarios)soma+=f.getSalario();return soma;}
        void listar(){if(funcionarios.isEmpty())System.out.println("Nenhum funcionário cadastrado");else for(int i=0;i<funcionarios.size();i++){System.out.print(i+": ");funcionarios.get(i).informa();}}
    }
    public static void main(String[] args){Scanner in=new Scanner(System.in);Empresa e=new Empresa("Exemplo");boolean rodando=true;
        while(rodando){System.out.println("1 Contratar | 2 Listar | 3 Demitir por nome | 4 Maior salário | 5 Buscar cargo | 6 Folha salarial | 0 Sair");String op=in.nextLine();
            switch(op){case "1"->{System.out.print("Nome, cargo, salário e dependentes: ");String n=in.nextLine(),c=in.nextLine();double s=Double.parseDouble(in.nextLine());int d=Integer.parseInt(in.nextLine());e.contratar(new Funcionario(n,c,s,d));}
                case "2"->e.listar();case "3"->{System.out.print("Nome: ");System.out.println(e.demitir(in.nextLine())?"Demitido.":"Não encontrado.");}
                case "4"->{Funcionario f=e.maiorSalario();if(f==null)System.out.println("Empresa sem funcionários.");else f.informa();}
                case "5"->{System.out.print("Cargo: ");ArrayList<Funcionario> achados=e.buscarPorCargo(in.nextLine());for(Funcionario f:achados)f.informa();if(achados.isEmpty())System.out.println("Nenhum funcionário encontrado.");}
                case "6"->System.out.printf("Folha de pagamento: R$ %.2f%n",e.folhaDePagamento());case "0"->rodando=false;default->System.out.println("Opção inválida.");}
        }in.close();}
}
