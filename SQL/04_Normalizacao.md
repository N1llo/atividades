# Aula de normalização — nove exercícios resolvidos

## 1. EMPREGADO_TEL (1FN)

`Telefones` viola 1FN porque guarda uma lista de valores numa célula. Separe os números:

```text
EMPREGADO(Cpf PK, Pnome, Unome)
EMPREGADO_TEL(Cpf PK/FK -> EMPREGADO, Telefone PK)
```

Para o empregado do enunciado, EMPREGADO_TEL contém duas linhas, uma por telefone.

## 2. DEP_EMP (anomalias e 3FN)

DFs: `Fcpf → Unome,Dnr`; `(Fcpf,Nome_dependente) → Parentesco`. A chave da relação original é `(Fcpf,Nome_dependente)`. Unome e Dnr dependem só de parte da chave, então há violação de 2FN; informações do departamento também podem depender de Dnr, mas essa DF não foi fornecida e não deve ser presumida.

- Inserção: não se consegue cadastrar um empregado sem dependente nessa tabela.
- Exclusão: remover o último dependente pode apagar também o sobrenome e o departamento do empregado.
- Atualização: o sobrenome/departamento do empregado se repete em todas as linhas dos dependentes; atualizar só algumas deixa valores conflitantes.

```text
EMPREGADO(Fcpf PK, Unome, Dnr)
DEPENDENTE(Fcpf PK/FK -> EMPREGADO, Nome_dependente PK, Parentesco)
```

## 3. ALOCACAO (2FN)

Chave composta: `(Fcpf,Pnr)`. DFs parciais: `Fcpf → Unome,Salario`; `Pnr → Projnome,Projlocal`. DF total: `(Fcpf,Pnr) → Horas`.

```text
EMPREGADO(Fcpf PK, Unome, Salario)
PROJETO(Pnr PK, Projnome, Projlocal)
ALOCACAO(Fcpf PK/FK, Pnr PK/FK, Horas)
```

## 4. PROJ_DEPT (3FN)

DFs: `Projnumero → Projnome,Projlocal,Dnum`; `Dnum → Dnome,Cpf_gerente`. Logo, `Projnumero → Dnum → Dnome,Cpf_gerente` é transitiva.

```text
PROJETO(Projnumero PK, Projnome, Projlocal, Dnum FK -> DEPARTAMENTO)
DEPARTAMENTO(Dnum PK, Dnome, Cpf_gerente)
```

Correspondem às relações PROJETO e DEPARTAMENTO do esquema EMPRESA.

## 5. Forma normal mais alta

- **a) DEPARTAMENTO(Dnumero,Dnome,Cpf_gerente): BCNF.** Dnumero e Dnome são chaves candidatas; ambas determinam os demais atributos, portanto todo determinante não trivial é superchave.
- **b) TRAB2(Fcpf,Pnr,Horas,Projlocal): 1FN.** Com chave `(Fcpf,Pnr)`, `Pnr → Projlocal` é dependência parcial de atributo não primo. Falha 2FN.
- **c) EMP2(Cpf,Unome,Dnr,Dnome): 2FN.** Cpf é chave simples, então não há dependência parcial; `Dnr → Dnome` produz dependência transitiva, logo falha 3FN.
- **d) RESP_LOCAL(Dnumero,Dlocal,Cpf_responsavel): 3FN.** As chaves candidatas são `(Dnumero,Dlocal)` e `(Dnumero,Cpf_responsavel)`. Todos os atributos são primos, atendendo 3FN, mas a DF `Cpf_responsavel → Dlocal` viola BCNF porque o determinante não é superchave.

## 6. RESP_LOCAL (FNBC)

Com as DFs acima, decomponha pela DF que viola BCNF:

```text
RESP_PESSOA_LOCAL(Cpf_responsavel PK, Dlocal)
DEPTO_RESP(Dnumero PK, Cpf_responsavel PK/FK -> RESP_PESSOA_LOCAL)
```

A junção é sem perda, mas deixa de preservar diretamente a DF `(Dnumero,Dlocal) → Cpf_responsavel`; precisa de regra/validação adicional.

## 7. EMP_PROJ_IDIOMA (4FN)

Projetos e idiomas são independentes para cada empregado: `Cpf ↠ Pnumero` e `Cpf ↠ Idioma`. Com 2 projetos e 2 idiomas para um CPF, a tabela combinada precisa de quatro linhas por redundância. Decomponha:

```text
EMP_PROJETO(Cpf PK/FK, Pnumero PK)
EMP_IDIOMA(Cpf PK/FK, Idioma PK)
```

## 8. FORNECE (5FN, sem regra cíclica)

Sem a regra de negócio cíclica, as projeções `R1(Fnome,Peca)`, `R2(Fnome,Projnome)` e `R3(Peca,Projnome)` não garantem a relação original sem tuplas espúrias. Contraexemplo com quatro fatos:

```text
FORNECE = {(F1,P1,J1), (F1,P2,J2), (F2,P1,J2), (F2,P2,J1)}
```

As três projeções contêm os pares `(F1,P1)`, `(F1,J2)` e `(P1,J2)`. Ao juntá-las, surge `(F1,P1,J2)`, que não estava na relação original. Portanto R1, R2 e R3 não são uma decomposição sem perda sob essa hipótese.

## 9. RELATORIO integrado (3FN)

`Dependentes` em lista viola 1FN; separe cada dependente. As DFs relevantes são `Cpf → Unome,Dnumero`; `Dnumero → Dnome,Cpf_gerente`; `Pnumero → Pnome,Plocal`; `(Cpf,Pnumero) → Horas`.

```text
EMPREGADO(Cpf PK, Unome, Dnumero FK -> DEPARTAMENTO)
DEPARTAMENTO(Dnumero PK, Dnome, Cpf_gerente)
PROJETO(Pnumero PK, Pnome, Plocal)
TRABALHA_EM(Cpf PK/FK -> EMPREGADO, Pnumero PK/FK -> PROJETO, Horas)
DEPENDENTE(Cpf PK/FK -> EMPREGADO, Nome_dependente PK)
```

O resultado corresponde às relações EMPREGADO, DEPARTAMENTO, PROJETO, TRABALHA_EM e DEPENDENTE do esquema EMPRESA. Campos adicionais de dependente (sexo, nascimento, parentesco) seriam mantidos em DEPENDENTE se fizerem parte da regra de negócio.
