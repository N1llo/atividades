import java.util.ArrayList;
import java.util.Scanner;
public class Playlist {
    static class Musica {
        private String titulo,artista,genero;private int duracao;
        Musica(String t,String a,String g,int d){titulo=t;artista=a;genero=g;duracao=d;}
        String getTitulo(){return titulo;}String getArtista(){return artista;}String getGenero(){return genero;}int getDuracao(){return duracao;}
        void informa(){System.out.printf("%s — %s | %s | %d s%n",titulo,artista,genero,duracao);}
    }
    static class Lista {
        private String nome;private ArrayList<Musica> musicas=new ArrayList<>();Lista(String n){nome=n;}
        void adicionar(Musica m){if(buscarPorTitulo(m.getTitulo())==null)musicas.add(m);else System.out.println("Música repetida: não foi adicionada.");}
        boolean remover(String titulo){return musicas.removeIf(m->m.getTitulo().equalsIgnoreCase(titulo));}
        Musica buscarPorTitulo(String titulo){for(Musica m:musicas)if(m.getTitulo().equalsIgnoreCase(titulo))return m;return null;}
        ArrayList<Musica> buscarPorArtista(String a){ArrayList<Musica> r=new ArrayList<>();for(Musica m:musicas)if(m.getArtista().equalsIgnoreCase(a))r.add(m);return r;}
        ArrayList<Musica> buscarPorGenero(String g){ArrayList<Musica> r=new ArrayList<>();for(Musica m:musicas)if(m.getGenero().equalsIgnoreCase(g))r.add(m);return r;}
        void listar(){System.out.println("Playlist: "+nome);for(int i=0;i<musicas.size();i++){System.out.print(i+": ");musicas.get(i).informa();}}
        int getQuantidade(){return musicas.size();}
        double duracaoTotal(){int segundos=0;for(Musica m:musicas)segundos+=m.getDuracao();return segundos/60.0;}
        void moverParaCima(int i){if(i>0&&i<musicas.size()){Musica anterior=musicas.get(i-1);musicas.set(i-1,musicas.get(i));musicas.set(i,anterior);}else System.out.println("Índice sem música anterior válido.");}
    }
    public static void main(String[] args){Scanner in=new Scanner(System.in);Lista p=new Lista("Favoritas");boolean rodando=true;
        while(rodando){System.out.println("1 Adicionar | 2 Remover título | 3 Buscar título | 4 Buscar artista | 5 Buscar gênero | 6 Listar | 7 Mover para cima | 8 Resumo | 0 Sair");String op=in.nextLine();
            switch(op){case "1"->{System.out.print("Título, artista, gênero, duração em segundos: ");p.adicionar(new Musica(in.nextLine(),in.nextLine(),in.nextLine(),Integer.parseInt(in.nextLine())));}
                case "2"->{System.out.print("Título: ");System.out.println(p.remover(in.nextLine())?"Removida.":"Não encontrada.");}
                case "3"->{System.out.print("Título: ");Musica m=p.buscarPorTitulo(in.nextLine());if(m==null)System.out.println("Não encontrada.");else m.informa();}
                case "4"->{System.out.print("Artista: ");p.buscarPorArtista(in.nextLine()).forEach(Musica::informa);}
                case "5"->{System.out.print("Gênero: ");p.buscarPorGenero(in.nextLine()).forEach(Musica::informa);}
                case "6"->p.listar();case "7"->{System.out.print("Índice: ");p.moverParaCima(Integer.parseInt(in.nextLine()));}
                case "8"->System.out.printf("Quantidade: %d | duração total: %.2f min%n",p.getQuantidade(),p.duracaoTotal());case "0"->rodando=false;default->System.out.println("Opção inválida.");}
        }in.close();}
}
