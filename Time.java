public class Time {
    private String nome;
    private int pontos;

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public int getPontos() { return pontos; }
    public void setPontos(int pontos) { this.pontos = pontos; }
    public void jogar(int pontosGanhos) { pontos += pontosGanhos; }

    public static void main(String[] args) {
        Time t1 = new Time();
        t1.setNome("Azuis"); t1.setPontos(0);
        Time t2 = new Time();
        t2.setNome("Vermelhos"); t2.setPontos(0);

        // Simulação: vitória de t1 (3 pontos) e derrota de t2 (0 pontos).
        t1.jogar(3); t2.jogar(0);
        System.out.printf("%s: %d pontos%n", t1.getNome(), t1.getPontos());
        System.out.printf("%s: %d pontos%n", t2.getNome(), t2.getPontos());
    }
}
