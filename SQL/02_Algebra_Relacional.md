# Exercício avulso — Álgebra relacional

Considere os dados DOCENTE, DEPARTAMENTO, DISCIPLINA e MINISTRA fornecidos no enunciado.

## 1. Produto cartesiano

Com 3 docentes e 3 departamentos, o resultado tem grau `4 + 3 = 7` e cardinalidade `3 × 3 = 9`. As combinações com departamento correspondente são Souza–Ciência Comp., Lima–Finanças e Santos–Física; as outras seis combinações não representam a lotação real.

O produto cartesiano sozinho combina todas as linhas sem critério. Para torná-lo significativo, selecione a condição de correspondência (`DOCENTE.depto = DEPARTAMENTO.depto`), isto é, use uma junção.

## 2. Junção natural e theta-join

**Natural:** há um atributo comum, `depto`; grau `4 + 3 − 1 = 6`. O resultado são as cinco linhas de docentes associadas aos respectivos departamentos, com uma só coluna `depto`.

**Theta-join:**

```text
DOCENTE ⋈(salario > orcamento) DEPARTAMENTO
= σ(DOCENTE.salario > DEPARTAMENTO.orcamento)
  (DOCENTE × DEPARTAMENTO)
```

Há 5 pares: (Souza, História), (Lima, História), (Santos, Física), (Santos, Música) e (Santos, História).

## 3. Diferença

```text
A = π_nome(σ_salario>70000(DOCENTE)) = {Lima, Santos}
B = π_nome(σ_depto='Física'(DOCENTE)) = {Santos}
A − B = {Lima}
B − A = ∅
```

A e B são compatíveis: têm uma coluna do mesmo domínio. Diferença não é comutativa: `A − B` mantém o que está apenas em A; invertendo a ordem, os conjuntos e o resultado mudam.

## 4. Divisão

Alvo: docentes que ministram **ambas** BD-101 e BD-315.

```text
LISTA_BD ← π_cod_disc(σ_cod_disc='BD-101' OR cod_disc='BD-315'(DISCIPLINA))
R ← π_matr,cod_disc(σ_cod_disc='BD-101' OR cod_disc='BD-315'(MINISTRA))
RESULTADO ← R ÷ LISTA_BD = {(101)}
```

O docente 101 (Souza) é o único que ministra BD-101 e BD-315. A divisão pode ser definida com operadores primitivos: `Candidatos ← π_matr(R)`; `Faltantes ← Candidatos × LISTA_BD − R`; `Resultado ← Candidatos − π_matr(Faltantes)`.

## 5. Consulta integrada

Selecione as disciplinas de Ciência Comp. com mais de 2 créditos, divida as ofertas de disciplinas por essa lista, junte as matrículas resultantes com DOCENTE, filtre o departamento e projete nome/salário.

```text
T1 ← σ_depto='Ciência Comp.' AND creditos>2(DISCIPLINA)
T2 ← π_cod_disc(T1)
T3 ← π_matr,cod_disc(MINISTRA)
T4 ← T3 ÷ T2 = {(101)}
T5 ← T4 ⋈ DOCENTE = {(101, Souza, Ciência Comp., 65000)}
T6 ← σ_depto='Ciência Comp.' OR depto='Finanças'(T5)
R  ← π_nome,salario(T6) = {(Souza, 65000)}
```

Expressão aninhada:

```text
π_nome,salario(
  σ_depto='Ciência Comp.' OR depto='Finanças'(
    π_matr,cod_disc(MINISTRA) ÷
    π_cod_disc(σ_depto='Ciência Comp.' AND creditos>2(DISCIPLINA))
    ⋈ DOCENTE
  )
)
```

O filtro de departamento e créditos precisa ocorrer antes da divisão para definir corretamente o conjunto de disciplinas exigidas. O filtro sobre o departamento do docente vem depois porque limita os docentes já identificados. Se outro docente cobrisse todas as disciplinas alvo, também apareceria.
