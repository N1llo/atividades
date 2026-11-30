import java.util.ArrayList;
public class SerieLimitada {
    private String nome; private int ano;
    private static final int MAXIMO_DE_INSTANCIAS=3;
    private static int contador=0;
    public SerieLimitada(String nome,int ano){if(contador>=MAXIMO_DE_INSTANCIAS)throw new IllegalStateException("Limite de séries atingido.");this.nome=nome;this.ano=ano;contador++;}
    public SerieLimitada(String nome){this(nome,2020);}
    public String toString(){return nome+" ("+ano+")";}
    public static void main(String[] args){ArrayList<SerieLimitada> series=new ArrayList<>();series.add(new SerieLimitada("Horizonte",2022));series.add(new SerieLimitada("Cidade",2019));series.add(new SerieLimitada("Estação"));series.forEach(System.out::println);}
}
