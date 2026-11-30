# Modelagem ER e mapeamento relacional

## Atividade 1 — Biblioteca

### Entidades e atributos

- **LIVRO** (`isbn` PK, título, editora, ano_publicacao).
- **AUTOR** (`autor_id` PK, nome, nacionalidade, data_nascimento).
- **EXEMPLAR** (`isbn` PK/FK, `numero_exemplar` PK, localizacao, estado). A chave composta identifica cópias físicas do mesmo livro.
- **LEITOR** (`leitor_id` PK, nome, email, telefone).
- **EMPRESTIMO** (`emprestimo_id` PK, retirada, devolucao_prevista, devolucao_real, `isbn`, `numero_exemplar`, `leitor_id`).
- Entidade associativa **LIVRO_AUTOR** (`isbn` PK/FK, `autor_id` PK/FK, ordem_autoria).

### Relacionamentos e cardinalidade

- LIVRO–AUTOR: N:M; um livro tem um ou mais autores e um autor pode escrever vários livros. Implementado por LIVRO_AUTOR.
- LIVRO–EXEMPLAR: 1:N; cada exemplar pertence a exatamente um livro; um livro pode ter vários exemplares.
- EXEMPLAR–EMPRESTIMO: 1:N ao longo do tempo; cada empréstimo é de um exemplar, e um exemplar pode aparecer em vários empréstimos históricos.
- LEITOR–EMPRESTIMO: 1:N; cada empréstimo pertence a um leitor; um leitor pode realizar vários empréstimos.

### Esquema relacional

```text
LIVRO(isbn PK, titulo, editora, ano_publicacao)
AUTOR(autor_id PK, nome, nacionalidade, data_nascimento)
LIVRO_AUTOR(isbn PK/FK -> LIVRO, autor_id PK/FK -> AUTOR, ordem_autoria)
EXEMPLAR(isbn PK/FK -> LIVRO, numero_exemplar PK, localizacao, estado)
LEITOR(leitor_id PK, nome, email, telefone)
EMPRESTIMO(emprestimo_id PK, isbn, numero_exemplar, leitor_id FK -> LEITOR,
           retirada, devolucao_prevista, devolucao_real,
           FK(isbn, numero_exemplar) -> EXEMPLAR)
```

## Atividade 2 — Clínica veterinária (EER)

### Entidades e atributos

- **PESSOA** (`cpf` PK, nome composto por `prenome` e `sobrenome`, telefone multivalorado).
- **TUTOR** (`cpf` PK/FK de PESSOA, data_cadastro).
- **FUNCIONARIO** (`cpf` PK/FK de PESSOA, registro_profissional, cargo).
- **VETERINARIO** (`cpf` PK/FK de FUNCIONARIO, crmv UNIQUE, especialidade).
- **RECEPCIONISTA** (`cpf` PK/FK de FUNCIONARIO, turno).
- **ANIMAL** (`animal_id` PK, nome, data_nascimento, tutor_cpf FK, idade derivada da data de nascimento).
- **CACHORRO** (`animal_id` PK/FK, raça, porte, castrado).
- **GATO** (`animal_id` PK/FK, raça, castrado).
- **AVE** (`animal_id` PK/FK, especie_ave, sabe_voar).
- **PESO_ANIMAL** (`animal_id` PK/FK, `data_medicao` PK, peso). O histórico representa a mudança do peso ao longo do tempo.
- **CONSULTA** (`consulta_id` PK, animal_id FK, veterinario_cpf FK, data_hora, diagnostico, valor_cobrado).
- **RECEITA** (entidade fraca de CONSULTA; PK composta por `consulta_id` e `numero_receita`, data_emissao).
- **ITEM_RECEITA** (`consulta_id` PK/FK, `numero_receita` PK/FK, `numero_item` PK, medicamento, posologia).

### Generalização/especialização e relacionamentos

- PESSOA → TUTOR/FUNCIONARIO: **sobreposta e total**. “E/ou” permite que a mesma pessoa exerça os dois papéis, e toda pessoa cadastrada tem pelo menos um deles.
- FUNCIONARIO → VETERINARIO/RECEPCIONISTA: **disjunta e total**, pois todo funcionário pertence a exatamente um dos dois tipos.
- ANIMAL → CACHORRO/GATO/AVE: **disjunta e total**, conforme a regra de espécie exclusiva.
- TUTOR–ANIMAL: 1:N; cada animal tem um tutor (hipótese necessária para uma FK simples), tutor tem um ou mais animais.
- VETERINARIO–CONSULTA: 1:N; cada consulta é conduzida por um veterinário.
- ANIMAL–CONSULTA: 1:N; cada consulta atende um animal.
- CONSULTA–RECEITA: 1:0..N; uma consulta pode não gerar receita ou gerar uma ou mais. RECEITA depende da consulta para existir. Se a regra pretendida for no máximo uma receita por consulta, `consulta_id` sozinho pode ser a PK.
- `valor_cobrado` pertence à CONSULTA, pois cada atendimento tem seu próprio valor.

### Esquema relacional da clínica

```text
PESSOA(cpf PK, prenome, sobrenome)
PESSOA_TELEFONE(cpf PK/FK -> PESSOA, telefone PK)
TUTOR(cpf PK/FK -> PESSOA, data_cadastro)
FUNCIONARIO(cpf PK/FK -> PESSOA, registro_profissional, cargo)
VETERINARIO(cpf PK/FK -> FUNCIONARIO, crmv UNIQUE, especialidade)
RECEPCIONISTA(cpf PK/FK -> FUNCIONARIO, turno)
ANIMAL(animal_id PK, nome, data_nascimento, tutor_cpf FK -> TUTOR)
CACHORRO(animal_id PK/FK -> ANIMAL, raca, porte, castrado)
GATO(animal_id PK/FK -> ANIMAL, raca, castrado)
AVE(animal_id PK/FK -> ANIMAL, especie_ave, sabe_voar)
PESO_ANIMAL(animal_id PK/FK -> ANIMAL, data_medicao PK, peso)
CONSULTA(consulta_id PK, animal_id FK -> ANIMAL,
         veterinario_cpf FK -> VETERINARIO, data_hora, diagnostico, valor_cobrado)
RECEITA(consulta_id PK/FK -> CONSULTA, numero_receita PK, data_emissao)
ITEM_RECEITA(consulta_id PK, numero_receita PK, numero_item PK,
             medicamento, posologia,
             FK(consulta_id, numero_receita) -> RECEITA)
```

O telefone multivalorado, histórico de peso e itens da receita viram relações próprias. Idade é derivada e não armazenada; calcula-se a partir de `data_nascimento`.
