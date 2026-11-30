public class Pessoa {
    private String nome;
    private int idade;
    private String sexo;
    private String cpf;
    public Pessoa(String nome, int idade, String sexo, String cpf) { this.nome=nome; this.idade=idade; this.sexo=sexo; this.cpf=cpf; }
    public Pessoa(String nome, int idade, String sexo) { this(nome,idade,sexo,"Não informado"); }
    public Pessoa(String nome, String cpf) { this(nome,0,"Não informado",cpf); }
    public void avaliar(){System.out.printf("%s | idade %d | %s | CPF %s%n",nome,idade,sexo,cpf);}
    public static void main(String[] args){new Pessoa("Ana",25,"Feminino","111.111.111-11").avaliar();new Pessoa("Bruno",30,"Masculino").avaliar();new Pessoa("Caio","333.333.333-33").avaliar();}
}
