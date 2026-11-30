# Soluções das atividades práticas de POO

Cada arquivo Java é independente e contém um `main` para demonstrar a solução. A revisão dos PDFs revelou atividades práticas adicionais que a lista anterior havia omitido; estas também estão incluídas. Quizzes não estão incluídos.

## Arquivos

1. `Caneta.java` — classe Caneta, status, tampa e escrita condicionada.
2. `Time.java` — pontuação acumulada e simulação de uma partida.
3. `Heranca_Empregado.java` — Empregado, Engenheiro e Secretaria com construtores e atributos protegidos.
4. `Heranca_Produtos.java` — hierarquia abstrata de produtos, método final e lista polimórfica.
5. `Heranca_Funcionarios.java` — Funcionario, Gerente e Estagiario com cadastro em menu e acréscimos sobrescritos.
6. `Interfaces_Veiculos.java` — interfaces de locomoção e lista de veículos aquáticos.
7. `Interfaces_Empresa.java` — autenticação de gerente, bloqueio após três falhas, reajuste e tributos.
8. `Pessoa.java` — três construtores sobrecarregados encadeados com `this(...)`.
9. `Alunos.java` — construtores sobrecarregados e contador estático de instâncias.
10. `ContaPoupanca.java` — rendimento calculado com constante estática.
11. `Utilitarios.java` — métodos estáticos sobrecarregados para encontrar o maior valor.
12. `SerieLimitada.java` — limite de instâncias e construtores sobrecarregados.
13. `Funcionarios_ArrayList.java` — menu para cadastrar, listar, remover e calcular acréscimos.
14. `Empresa_ArrayList.java` — contratação, demissão, busca, maior salário e folha de pagamento.
15. `Playlist.java` — gerenciamento de músicas, buscas, duração, prevenção de duplicatas e reordenação.
16. `GerenciadorDeImpostos.java` — interface tributável, contas, seguro e soma polimórfica.

As classes auxiliares estão aninhadas na classe principal de cada arquivo para facilitar a execução isolada. As taxas e valores usados nos exercícios que pedem criação por bom senso são exemplos didáticos.

No exercício de herança, `Funcionario` foi mantida concreta porque a aplicação permite cadastrar funcionários comuns; ela poderia ser abstrata se o sistema só admitisse categorias especializadas. Na lista de `Aquatico`, entram `CarroAnfibio`, `Barco` e `Hidroaviao`.

Use Java 17 ou superior. Em um terminal, entre nesta pasta e compile/execute o arquivo desejado, por exemplo:

```text
javac Caneta.java
java Caneta
```
