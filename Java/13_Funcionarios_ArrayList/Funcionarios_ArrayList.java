import java.util.ArrayList;
import java.util.Scanner;
public class Funcionarios_ArrayList {
    static class Funcionario {
        String nome,cargo;double salario;int dependentes;
        Funcionario(String n,String c,double s,int d){nome=n;cargo=c;salario=s;dependentes=d;}
        double calculaAcrescimo(){return salario*0.01*dependentes;}
        void informa(){System.out.printf("%s | %s | R$ %.2f | dependentes: %d%n",nome,cargo,salario,dependentes);}
    }
    public static void main(String[] args){
        Scanner in=new Scanner(System.in);ArrayList<Funcionario> funcionarios=new ArrayList<>();boolean rodando=true;
        while(rodando){System.out.println("1 Cadastrar | 2 Listar | 3 Remover por índice | 4 Calcular acréscimos | 0 Sair");String op=in.nextLine();
            switch(op){
                case "1"->{System.out.print("Nome: ");String n=in.nextLine();System.out.print("Cargo: ");String c=in.nextLine();System.out.print("Salário: ");double s=Double.parseDouble(in.nextLine());System.out.print("Dependentes: ");int d=Integer.parseInt(in.nextLine());funcionarios.add(new Funcionario(n,c,s,d));}
                case "2"->{if(funcionarios.isEmpty())System.out.println("Nenhum funcionário cadastrado");for(int i=0;i<funcionarios.size();i++){System.out.print(i+": ");funcionarios.get(i).informa();}}
                case "3"->{System.out.print("Índice: ");int i=Integer.parseInt(in.nextLine());if(i>=0&&i<funcionarios.size()){funcionarios.remove(i);System.out.println("Removido.");}else System.out.println("Índice inválido.");}
                case "4"->{for(Funcionario f:funcionarios)System.out.printf("%s: acréscimo R$ %.2f%n",f.nome,f.calculaAcrescimo());}
                case "0"->rodando=false;default->System.out.println("Opção inválida.");
            }
        }in.close();
    }
}
