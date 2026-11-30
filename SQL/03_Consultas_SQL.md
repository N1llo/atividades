# Aula de SQL — cinco exercícios resolvidos

## 1. Docentes entre R$ 50.000 e R$ 90.000, em ordem decrescente

```text
π_nome,salario(σ_50000≤salario≤90000(DOCENTE))
```

```sql
SELECT nome, salario
FROM DOCENTE
WHERE salario BETWEEN 50000 AND 90000
ORDER BY salario DESC;
```

Resultado: Lima — 90.000; Souza — 65.000; El Said — 60.000.

## 2. Disciplinas de Ciência Comp. com 4 créditos

```text
π_cod_disc,titulo(σ_depto='Ciência Comp.' AND creditos=4(DISCIPLINA))
```

```sql
SELECT cod_disc, titulo
FROM DISCIPLINA
WHERE depto = 'Ciência Comp.' AND creditos = 4;
```

Resultado: BD-101 — Introdução a Banco de Dados; BD-315 — Banco de Dados Avançado.

## 3. Docente, departamento e prédio no Bloco B

```text
π_nome,depto,predio(σ_predio='Bloco B'(DOCENTE ⋈ DEPARTAMENTO))
```

```sql
SELECT D.nome, P.depto, P.predio
FROM DOCENTE AS D
JOIN DEPARTAMENTO AS P ON P.depto = D.depto
WHERE P.predio = 'Bloco B';
```

Resultado: Lima — Finanças — Bloco B; El Said — História — Bloco B.

## 4. Docentes que não ministram disciplina

```text
π_nome(DOCENTE) − π_nome(DOCENTE ⋈ MINISTRA)
```

```sql
SELECT nome FROM DOCENTE
EXCEPT
SELECT D.nome
FROM DOCENTE AS D
JOIN MINISTRA AS M ON M.matr = D.matr;
```

Alternativa que também funciona em MySQL:

```sql
SELECT D.nome
FROM DOCENTE AS D
LEFT JOIN MINISTRA AS M ON M.matr = D.matr
WHERE M.matr IS NULL;
```

Resultado: Mozart.

## 5. Quantidade de disciplinas e créditos por departamento

```text
γ_depto; COUNT(*), SUM(creditos)(DISCIPLINA)
```

```sql
SELECT depto, COUNT(*) AS qtd, SUM(creditos) AS total_cred
FROM DISCIPLINA
GROUP BY depto
ORDER BY total_cred DESC, depto;
```

Resultado: Ciência Comp. — 3 — 10; Finanças — 1 — 4; Física — 1 — 4; História — 1 — 4. Música não forma grupo porque não tem disciplinas cadastradas.
