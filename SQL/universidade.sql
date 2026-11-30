PRAGMA foreign_keys = ON;

DROP TABLE IF EXISTS MINISTRA;
DROP TABLE IF EXISTS ALUNO;
DROP TABLE IF EXISTS DISCIPLINA;
DROP TABLE IF EXISTS DOCENTE;
DROP TABLE IF EXISTS DEPARTAMENTO;

CREATE TABLE DEPARTAMENTO (
    depto TEXT PRIMARY KEY,
    predio TEXT NOT NULL,
    orcamento NUMERIC NOT NULL DEFAULT 0
);

CREATE TABLE DOCENTE (
    matr INTEGER PRIMARY KEY,
    nome TEXT NOT NULL,
    depto TEXT NOT NULL REFERENCES DEPARTAMENTO(depto),
    salario NUMERIC CHECK (salario > 0)
);

CREATE TABLE DISCIPLINA (
    cod_disc TEXT PRIMARY KEY,
    titulo TEXT NOT NULL,
    depto TEXT NOT NULL REFERENCES DEPARTAMENTO(depto),
    creditos INTEGER NOT NULL DEFAULT 4
);

CREATE TABLE ALUNO (
    matr TEXT PRIMARY KEY,
    nome TEXT NOT NULL,
    depto TEXT NOT NULL REFERENCES DEPARTAMENTO(depto),
    cred_total INTEGER NOT NULL DEFAULT 0
);

CREATE TABLE MINISTRA (
    matr INTEGER NOT NULL REFERENCES DOCENTE(matr),
    cod_disc TEXT NOT NULL REFERENCES DISCIPLINA(cod_disc),
    semestre INTEGER NOT NULL CHECK (semestre IN (1, 2)),
    ano INTEGER NOT NULL,
    PRIMARY KEY (matr, cod_disc, semestre, ano)
);

INSERT INTO DEPARTAMENTO VALUES
('Ciência Comp.', 'Bloco A', 100000),
('Finanças', 'Bloco B', 120000),
('Física', 'Bloco C', 70000),
('Música', 'Bloco D', 80000),
('História', 'Bloco B', 60000);

INSERT INTO DOCENTE VALUES
(101, 'Souza', 'Ciência Comp.', 65000),
(121, 'Lima', 'Finanças', 90000),
(151, 'Mozart', 'Música', 40000),
(222, 'Santos', 'Física', 95000),
(323, 'El Said', 'História', 60000);

INSERT INTO DISCIPLINA VALUES
('BD-101', 'Introdução a Banco de Dados', 'Ciência Comp.', 4),
('BD-315', 'Banco de Dados Avançado', 'Ciência Comp.', 4),
('BD-347', 'Processamento de Consultas', 'Ciência Comp.', 2),
('FIN-201', 'Finanças Corporativas', 'Finanças', 4),
('FIS-101', 'Mecânica Clássica', 'Física', 4),
('HIS-110', 'História Contemporânea', 'História', 4);

INSERT INTO MINISTRA VALUES
(101, 'BD-101', 1, 2026),
(101, 'BD-315', 1, 2026),
(101, 'BD-347', 2, 2025),
(121, 'FIN-201', 1, 2026),
(121, 'BD-315', 2, 2025),
(222, 'FIS-101', 1, 2026),
(222, 'BD-315', 1, 2026),
(323, 'HIS-110', 2, 2025);

INSERT INTO ALUNO VALUES
('A01', 'Carla', 'Ciência Comp.', 120),
('A02', 'Bruno', 'Finanças', 80),
('A03', 'Débora', 'Ciência Comp.', 60),
('A04', 'Eduardo', 'Física', 100),
('A05', 'Fernanda', 'Música', 40);

-- 1. Docentes com salário entre 50.000 e 90.000, em ordem decrescente.
SELECT nome, salario FROM DOCENTE
WHERE salario BETWEEN 50000 AND 90000 ORDER BY salario DESC;

-- 2. Disciplinas de Ciência Comp. com quatro créditos.
SELECT cod_disc, titulo FROM DISCIPLINA
WHERE depto = 'Ciência Comp.' AND creditos = 4;

-- 3. Docente e departamento em prédio Bloco B.
SELECT D.nome, P.depto, P.predio
FROM DOCENTE AS D JOIN DEPARTAMENTO AS P ON D.depto = P.depto
WHERE P.predio = 'Bloco B';

-- 4. Docentes que não ministram disciplinas.
SELECT D.nome FROM DOCENTE AS D
LEFT JOIN MINISTRA AS M ON M.matr = D.matr
WHERE M.matr IS NULL;

-- 5. Quantidade de disciplinas e créditos por departamento.
SELECT depto, COUNT(*) AS qtd, SUM(creditos) AS total_cred
FROM DISCIPLINA GROUP BY depto ORDER BY total_cred DESC, depto;
