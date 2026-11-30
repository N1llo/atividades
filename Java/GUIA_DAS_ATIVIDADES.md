# Guia das atividades práticas de POO

Cada arquivo é independente. A classe principal tem o mesmo nome do arquivo e contém o ponto de entrada `public static void main(String[] args)`. Rode somente a classe que corresponde ao exercício.

| Arquivo / classe main | Atividade | Construtores em destaque |
|---|---|---|
| `Caneta.java` / `Caneta` | Encapsulamento, estado, tampa e escrita condicionada | `Caneta(String, double, boolean)` |
| `Time.java` / `Time` | Atributos, métodos e pontuação dos times | Construtor padrão, sem declaração explícita |
| `Heranca_Empregado.java` / `Heranca_Empregado` | Herança entre empregado, engenheiro e secretaria | `Empregado(int, String)`, `Engenheiro(...)`, `Secretaria(...)` |
| `Heranca_Produtos.java` / `Heranca_Produtos` | Classes abstratas, sobrescrita e polimorfismo | `Produto(...)`, `Alimenticio(...)`, `Limpeza(...)`, `Pao(...)`, `Macarrao(...)` |
| `Heranca_Funcionarios.java` / `Heranca_Funcionarios` | Herança e cálculo de acréscimos sobrescrito | `Funcionario(...)`, `Gerente(...)`, `Estagiario(...)` |
| `Interfaces_Veiculos.java` / `Interfaces_Veiculos` | Interfaces e polimorfismo de veículos | `Veiculo(...)`, `Carro(...)`, `CarroAnfibio(...)`, `Barco(...)`, `Hidroaviao(...)` |
| `Interfaces_Empresa.java` / `Interfaces_Empresa` | Interfaces, autenticação, reajustes e tributos | `Funcionario(...)`, `Gerente(...)`, `Estagiario(...)`, `Empresa(String)` |
| `Pessoa.java` / `Pessoa` | Sobrecarga e encadeamento com `this(...)` | `Pessoa(String, int, String, String)`, `Pessoa(String, int, String)`, `Pessoa(String, String)` |
| `Alunos.java` / `Alunos` | Construtores sobrecarregados e contador estático | `Aluno(String, int)`, `Aluno(String)` |
| `ContaPoupanca.java` / `ContaPoupanca` | Constante estática e rendimento | `ContaPoupanca(double)` |
| `Utilitarios.java` / `Utilitarios` | Métodos estáticos sobrecarregados | Sem construtor explícito; uso direto dos métodos estáticos |
| `SerieLimitada.java` / `SerieLimitada` | Limite de instâncias e sobrecarga | `SerieLimitada(String, int)`, `SerieLimitada(String)` |
| `Funcionarios_ArrayList.java` / `Funcionarios_ArrayList` | Cadastro, listagem, remoção e acréscimos com `ArrayList` | `Funcionario(String, String, double, int)` |
| `Empresa_ArrayList.java` / `Empresa_ArrayList` | Contratação, demissão, buscas e folha de pagamento | `Funcionario(...)`, `Empresa(String)` |
| `Playlist.java` / `Playlist` | Gerenciamento de músicas com `ArrayList` | `Musica(String, String, String, int)`, `Lista(String)` |
| `GerenciadorDeImpostos.java` / `GerenciadorDeImpostos` | Interface tributável e soma polimórfica de impostos | `ContaCorrente(String, double)`, `SeguroDeVida(String, double)` |

## Main, construtores e classes auxiliares

- **Main:** cada arquivo marca o início da execução com `// MAIN`. A assinatura é `public static void main(String[] args)`. O nome da classe indicada acima é o que se executa.
- **Construtor:** tem o mesmo nome da classe e não possui tipo de retorno. O comentário inicial de cada código lista os construtores usados na atividade.
- **Sobrecarga:** versões com o mesmo nome e parâmetros diferentes. `this(...)` chama outro construtor da mesma classe; `super(...)` chama o construtor da classe mãe.
- **Classes auxiliares:** tipos como `Funcionario`, `Gerente` e `Musica` estão dentro do arquivo principal para manter cada atividade executável isoladamente.

Use Java 17 ou superior. Quizzes não estão incluídos.
