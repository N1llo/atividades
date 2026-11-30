# Atividades de Python

Material autoral com enunciados e soluções em Python 3. Faça cada exercício antes de consultar a resposta.

## 1. Cadastro: variáveis e strings
**Enunciado:** Leia nome, idade e cidade. Apresente os dados em uma frase e calcule quantos anos faltam para chegar aos 100.

**Solução:**
    nome = input("Nome: ")
    idade = int(input("Idade: "))
    cidade = input("Cidade: ")
    print(f"{nome}, {idade} anos, mora em {cidade}.")
    print(f"Faltam {100 - idade} anos para chegar aos 100.")

## 2. Compra: operadores matemáticos
**Enunciado:** Leia preço e quantidade. Calcule subtotal, desconto de 10% e total, exibindo duas casas decimais.

**Solução:**
    preco = float(input("Preço unitário: R$ "))
    quantidade = int(input("Quantidade: "))
    subtotal = preco * quantidade
    desconto = subtotal * 0.10
    print(f"Total: R$ {subtotal - desconto:.2f}")

## 3. Frase: manipulação de strings
**Enunciado:** Leia uma frase e mostre maiúsculas, minúsculas, número de caracteres e se contém a palavra python sem diferenciar caixa.

**Solução:**
    frase = input("Frase: ")
    print(frase.upper())
    print(frase.lower())
    print("Caracteres:", len(frase))
    print("Contém python?", "python" in frase.lower())

## 4. Notas: listas e operadores
**Enunciado:** Leia quatro notas, armazene em uma lista e mostre média, maior, menor e notas em ordem crescente.

**Solução:**
    notas = []
    for n in range(4):
        notas.append(float(input(f"Nota {n + 1}: ")))
    print("Média:", sum(notas) / len(notas))
    print("Maior e menor:", max(notas), min(notas))
    print("Ordenadas:", sorted(notas))

## 5. Aprovação: relacionais, lógicos e decisão
**Enunciado:** A aprovação exige média >= 7 e frequência >= 75%. Leia os dados e informe aprovado ou reprovado.

**Solução:**
    media = float(input("Média: "))
    frequencia = float(input("Frequência (%): "))
    if media >= 7 and frequencia >= 75:
        print("Aprovado")
    else:
        print("Reprovado")

## 6. Caixa: decisão, repetição e matemática
**Enunciado:** Leia valor inteiro positivo e calcule quantidade mínima de notas de 100, 50, 20, 10, 5 e 2 reais. Avise se não for possível formar o valor exato.

**Solução:**
    valor = int(input("Saque: R$ "))
    if valor <= 0:
        print("Informe valor positivo")
    else:
        restante = valor
        for nota in (100, 50, 20, 10, 5, 2):
            qtd = restante // nota
            restante %= nota
            if qtd:
                print(qtd, "nota(s) de R$", nota)
        if restante:
            print("Não é possível formar o valor exato")

## 7. Pares: repetição e listas
**Enunciado:** Leia inteiros até zero. Armazene os pares, exceto o zero; ao final, mostre lista e soma, ou avise se não houve pares.

**Solução:**
    pares = []
    while True:
        numero = int(input("Número (0 encerra): "))
        if numero == 0:
            break
        if numero % 2 == 0:
            pares.append(numero)
    if pares:
        print(pares, sum(pares))
    else:
        print("Nenhum par informado")

## 8. Conversor: funções
**Enunciado:** Crie uma função que converte Celsius para Fahrenheit (C * 9 / 5 + 32). Leia e exiba a temperatura convertida.

**Solução:**
    def para_fahrenheit(celsius):
        return celsius * 9 / 5 + 32
    c = float(input("Celsius: "))
    print(para_fahrenheit(c))

## 9. Relatório: arquivos e repetição
**Enunciado:** Leia nomes e notas até nome vazio; grave pares no arquivo notas.txt e depois leia e mostre o conteúdo. Use UTF-8 e trate arquivo inexistente.

**Solução:**
    with open("notas.txt", "w", encoding="utf-8") as arquivo:
        while True:
            nome = input("Nome (vazio encerra): ").strip()
            if not nome:
                break
            nota = float(input("Nota: "))
            arquivo.write(f"{nome};{nota:.2f}\n")
    try:
        with open("notas.txt", "r", encoding="utf-8") as arquivo:
            for linha in arquivo:
                print(linha.strip())
    except FileNotFoundError:
        print("Arquivo não encontrado")

## 10. Média: funções e listas
**Enunciado:** Faça uma função que calcule a média de uma lista; para lista vazia, retorne None. Leia números separados por espaço e teste a função.

**Solução:**
    def media(valores):
        if not valores:
            return None
        return sum(valores) / len(valores)
    valores = [float(x) for x in input("Números: ").split()]
    resultado = media(valores)
    if resultado is None:
        print("Lista vazia")
    else:
        print(f"Média: {resultado:.2f}")

**Conteúdos:** variáveis, strings, listas, operadores aritméticos/relacionais/lógicos, decisões, repetições, funções, leitura e escrita de arquivos.
