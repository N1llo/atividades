# Atividades de SQL — Loja

Material autoral com enunciados e gabarito. Use SQLite 3. Execute primeiro o esquema abaixo; depois resolva cada atividade. Não são quizzes.

## Banco de dados

```sql
PRAGMA foreign_keys = ON;
CREATE TABLE clientes (
 id INTEGER PRIMARY KEY,
 nome TEXT NOT NULL,
 cidade TEXT NOT NULL,
 email TEXT UNIQUE
);
CREATE TABLE produtos (
 id INTEGER PRIMARY KEY,
 nome TEXT NOT NULL,
 categoria TEXT NOT NULL,
 preco REAL NOT NULL CHECK (preco >= 0),
 estoque INTEGER NOT NULL CHECK (estoque >= 0)
);
CREATE TABLE pedidos (
 id INTEGER PRIMARY KEY,
 cliente_id INTEGER NOT NULL REFERENCES clientes(id),
 data_pedido TEXT NOT NULL,
 status TEXT NOT NULL
);
CREATE TABLE itens_pedido (
 pedido_id INTEGER NOT NULL REFERENCES pedidos(id),
 produto_id INTEGER NOT NULL REFERENCES produtos(id),
 quantidade INTEGER NOT NULL CHECK (quantidade > 0),
 preco_unitario REAL NOT NULL,
 PRIMARY KEY (pedido_id, produto_id)
);
INSERT INTO clientes VALUES
(1,'Ana Lima','Campinas','ana@email.com'),(2,'Bruno Alves','Santos','bruno@email.com'),
(3,'Carla Souza','Campinas','carla@email.com'),(4,'Diego Reis','São Paulo','diego@email.com');
INSERT INTO produtos VALUES
(1,'Teclado','Periféricos',120,15),(2,'Mouse','Periféricos',70,25),
(3,'Monitor','Monitores',950,8),(4,'Cabo USB','Acessórios',25,40),
(5,'Webcam','Acessórios',180,0);
INSERT INTO pedidos VALUES
(1,1,'2025-03-01','pago'),(2,2,'2025-03-02','pago'),
(3,1,'2025-03-10','pendente'),(4,3,'2025-03-11','pago');
INSERT INTO itens_pedido VALUES
(1,1,1,120),(1,2,2,70),(2,3,1,950),(3,4,3,25),(4,2,1,70),(4,4,2,25);
```

## Atividades

1. Liste nome e cidade dos clientes, ordenando por nome.
2. Liste produtos com preço entre R$ 50 e R$ 200, do mais caro para o mais barato.
3. Mostre nome e valor total em estoque de cada produto (preço × quantidade).
4. Conte quantos produtos existem em cada categoria; exiba somente categorias com pelo menos dois produtos.
5. Liste cada pedido com nome do cliente, data e status.
6. Para cada pedido, calcule o valor total considerando quantidade × preço unitário.
7. Liste clientes que ainda não fizeram nenhum pedido.
8. Mostre produtos cujo preço é maior que a média de preços.
9. Aumente em 10% o preço dos produtos da categoria Acessórios.
10. Registre um novo cliente (id 5, Eva Rocha, Recife, eva@email.com) e um produto (id 6, Headset, Periféricos, R$ 250, estoque 12).
11. Exclua pedidos pendentes. Antes de executar, remova seus itens para respeitar a chave estrangeira.
12. Crie uma visão chamada resumo_pedidos com id do pedido, cliente, data, status e total; consulte a visão em ordem decrescente do total.

## Gabarito comentado

### 1
```sql
SELECT nome, cidade FROM clientes ORDER BY nome;
```

### 2
```sql
SELECT nome, preco FROM produtos WHERE preco BETWEEN 50 AND 200 ORDER BY preco DESC;
```

### 3
```sql
SELECT nome, preco * estoque AS valor_em_estoque FROM produtos ORDER BY nome;
```

### 4
```sql
SELECT categoria, COUNT(*) AS quantidade
FROM produtos GROUP BY categoria HAVING COUNT(*) >= 2;
```

### 5
```sql
SELECT p.id, c.nome AS cliente, p.data_pedido, p.status
FROM pedidos p JOIN clientes c ON c.id = p.cliente_id
ORDER BY p.id;
```

### 6
```sql
SELECT pedido_id, SUM(quantidade * preco_unitario) AS total
FROM itens_pedido GROUP BY pedido_id ORDER BY pedido_id;
```

### 7
```sql
SELECT c.nome FROM clientes c
LEFT JOIN pedidos p ON p.cliente_id = c.id
WHERE p.id IS NULL;
```

### 8
```sql
SELECT nome, preco FROM produtos
WHERE preco > (SELECT AVG(preco) FROM produtos);
```

### 9
```sql
UPDATE produtos SET preco = preco * 1.10 WHERE categoria = 'Acessórios';
```

### 10
```sql
INSERT INTO clientes (id, nome, cidade, email)
VALUES (5, 'Eva Rocha', 'Recife', 'eva@email.com');
INSERT INTO produtos (id, nome, categoria, preco, estoque)
VALUES (6, 'Headset', 'Periféricos', 250, 12);
```

### 11
```sql
DELETE FROM itens_pedido WHERE pedido_id IN (SELECT id FROM pedidos WHERE status = 'pendente');
DELETE FROM pedidos WHERE status = 'pendente';
```

### 12
```sql
CREATE VIEW resumo_pedidos AS
SELECT p.id AS pedido_id, c.nome AS cliente, p.data_pedido, p.status,
       COALESCE(SUM(i.quantidade * i.preco_unitario), 0) AS total
FROM pedidos p JOIN clientes c ON c.id = p.cliente_id
LEFT JOIN itens_pedido i ON i.pedido_id = p.id
GROUP BY p.id, c.nome, p.data_pedido, p.status;
SELECT * FROM resumo_pedidos ORDER BY total DESC;
```
