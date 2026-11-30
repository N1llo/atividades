import java.util.ArrayList;
public class Alunos {
    static class Aluno {
        private String nome; private int anoNascimento; private static int total;
        Aluno(String nome,int ano){this.nome=nome;this.anoNascimento=ano;total++;}
        Aluno(String nome){this(nome,2000);}
        public String toString(){return nome+" (nascido em "+anoNascimento+")";}
        static int getTotal(){return total;}
    }
    public static void main(String[] args){ArrayList<Aluno> lista=new ArrayList<>();lista.add(new Aluno("Ana",2003));lista.add(new Aluno("Beto"));lista.add(new Aluno("Caio",2002));lista.forEach(System.out::println);System.out.println("Total de alunos: "+Aluno.getTotal());}
}
