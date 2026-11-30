public class Heranca_Empregado {
    static class Empregado {
        protected int matricula;
        protected String nome;
        public Empregado(int matricula, String nome) {
            this.matricula = matricula; this.nome = nome;
        }
        public String getNome() { return nome; }
        public void setNome(String nome) { this.nome = nome; }
        public int getMatricula() { return matricula; }
        public void setMatricula(int matricula) { this.matricula = matricula; }
    }
    static class Engenheiro extends Empregado {
        private String formacao;
        public Engenheiro(int m, String n, String f) { super(m, n); formacao = f; }
        public String getFormacao() { return formacao; }
        public void setFormacao(String formacao) { this.formacao = formacao; }
        public void gerenciarObra() { System.out.println("Engenheiro " + nome + " gerencia a obra."); }
    }
    static class Secretaria extends Empregado {
        private String funcao;
        public Secretaria(int m, String n, String f) { super(m, n); funcao = f; }
        public String getFuncao() { return funcao; }
        public void setFuncao(String funcao) { this.funcao = funcao; }
        public void imprimirDocumentos() { System.out.println("Secretaria " + nome + " imprime documentos."); }
    }
    public static void main(String[] args) {
        Engenheiro e = new Engenheiro(101, "Ana", "Civil");
        Secretaria s = new Secretaria(202, "Bia", "Administrativa");
        e.gerenciarObra(); s.imprimirDocumentos();
    }
}
