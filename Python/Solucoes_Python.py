"""Soluções executáveis das atividades de Python. Execute e escolha de 1 a 10."""


def atividade_1():
    nome = input("Nome: ")
    idade = int(input("Idade: "))
    cidade = input("Cidade: ")
    print(f"{nome}, {idade} anos, mora em {cidade}.")
    print(f"Faltam {100 - idade} anos para chegar aos 100.")


def atividade_2():
    preco = float(input("Preço unitário: R$ "))
    quantidade = int(input("Quantidade: "))
    subtotal = preco * quantidade
    desconto = subtotal * 0.10
    print(f"Subtotal: R$ {subtotal:.2f}")
    print(f"Desconto: R$ {desconto:.2f}")
    print(f"Total: R$ {subtotal - desconto:.2f}")


def atividade_3():
    frase = input("Frase: ")
    print("Maiúsculas:", frase.upper())
    print("Minúsculas:", frase.lower())
    print("Caracteres:", len(frase))
    print("Contém python?", "python" in frase.lower())


def atividade_4():
    notas = []
    for n in range(4):
        notas.append(float(input(f"Nota {n + 1}: ")))
    print(f"Média: {sum(notas) / len(notas):.2f}")
    print(f"Maior: {max(notas):.2f} | Menor: {min(notas):.2f}")
    print("Ordem crescente:", sorted(notas))


def atividade_5():
    media = float(input("Média: "))
    frequencia = float(input("Frequência (%): "))
    if media >= 7 and frequencia >= 75:
        print("Aprovado")
    else:
        print("Reprovado")


def atividade_6():
    valor = int(input("Saque (valor inteiro em reais): R$ "))
    if valor <= 0:
        print("Informe um valor positivo.")
        return

    notas = (100, 50, 20, 10, 5, 2)
    # Programação dinâmica encontra uma combinação exata com o menor número de notas.
    melhor = [None] * (valor + 1)
    melhor[0] = []
    for total in range(1, valor + 1):
        for nota in notas:
            anterior = total - nota
            if anterior >= 0 and melhor[anterior] is not None:
                tentativa = melhor[anterior] + [nota]
                if melhor[total] is None or len(tentativa) < len(melhor[total]):
                    melhor[total] = tentativa

    if melhor[valor] is None:
        print("Não é possível formar o valor exato com as notas disponíveis.")
        return

    for nota in notas:
        quantidade = melhor[valor].count(nota)
        if quantidade:
            print(f"{quantidade} nota(s) de R$ {nota}")


def atividade_7():
    pares = []
    while True:
        numero = int(input("Número (0 encerra): "))
        if numero == 0:
            break
        if numero % 2 == 0:
            pares.append(numero)
    if pares:
        print("Pares:", pares)
        print("Soma:", sum(pares))
    else:
        print("Nenhum número par foi informado.")


def celsius_para_fahrenheit(celsius):
    return celsius * 9 / 5 + 32


def atividade_8():
    celsius = float(input("Temperatura em °C: "))
    print(f"{celsius_para_fahrenheit(celsius):.1f} °F")


def atividade_9():
    with open("notas.txt", "w", encoding="utf-8") as arquivo:
        while True:
            nome = input("Nome (vazio encerra): ").strip()
            if not nome:
                break
            nota = float(input("Nota: "))
            arquivo.write(f"{nome};{nota:.2f}\n")

    try:
        with open("notas.txt", "r", encoding="utf-8") as arquivo:
            print("Relatório:")
            for linha in arquivo:
                nome, nota = linha.strip().split(";", maxsplit=1)
                print(f"{nome}: {nota}")
    except FileNotFoundError:
        print("O arquivo não foi encontrado.")


def calcular_media(valores):
    if not valores:
        return None
    return sum(valores) / len(valores)


def atividade_10():
    entrada = input("Números separados por espaço (vazio = lista vazia): ")
    valores = [float(item) for item in entrada.split()]
    media = calcular_media(valores)
    if media is None:
        print("A lista está vazia.")
    else:
        print(f"Média: {media:.2f}")


def main():
    atividades = {
        1: atividade_1,
        2: atividade_2,
        3: atividade_3,
        4: atividade_4,
        5: atividade_5,
        6: atividade_6,
        7: atividade_7,
        8: atividade_8,
        9: atividade_9,
        10: atividade_10,
    }
    print("Soluções de Python — escolha uma atividade de 1 a 10")
    try:
        escolha = int(input("Atividade: "))
    except ValueError:
        print("Digite um número inteiro.")
        return
    atividade = atividades.get(escolha)
    if atividade is None:
        print("Atividade inválida.")
    else:
        atividade()


if __name__ == "__main__":
    main()
