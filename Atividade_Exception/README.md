# Atividade - Tratamento de Exceções

Curso: Bacharelado em Sistemas de Informação  
Professor: Dr. Cleber Jorge Lira de Santana  

---

## Questão 1

Explique com suas palavras o que é uma exceção em Java. Por que o tratamento de exceções é importante em aplicações reais?

Uma exceção em Java é um problema que acontece durante a execução do programa e pode interromper o seu funcionamento normal. Por exemplo, tentar acessar uma posição que não existe em um vetor ou tentar abrir um arquivo que não foi encontrado.

O tratamento de exceções é importante porque permite lidar com esses erros de forma controlada, evitando que o programa simplesmente pare de funcionar e permitindo mostrar uma mensagem mais clara para o usuário.

---

## Questão 2

Complete o quadro abaixo indicando se as exceções são verificadas (checked) ou não verificadas (unchecked):

| Exceção                        | Tipo      |
|--------------------------------|-----------|
| NullPointerException           | Unchecked |
| IOException                    | Checked   |
| ArithmeticException            | Unchecked |
| FileNotFoundException          | Checked   |
| ArrayIndexOutOfBoundsException | Unchecked |

---

## Questão 3

Explique o que acontece no seguinte código e indique o que será impresso na tela:

```java
public class TesteExcecao {
    public static void main(String[] args) {
        try {
            int[] numeros = {1, 2, 3};
            System.out.println(numeros[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Erro: índice fora do limite!");
        } finally {
            System.out.println("Bloco finally executado.");
        }
    }
}
```

O vetor `numeros` possui três posições, com índices 0, 1 e 2. Quando o programa tenta acessar `numeros[5]`, ocorre uma `ArrayIndexOutOfBoundsException`, porque essa posição não existe.

O bloco `catch` captura essa exceção e mostra a mensagem de erro. Depois disso, o bloco `finally` também é executado.

Saída:

```text
Erro: índice fora do limite!
Bloco finally executado.
```

---

## Questão 4

Por que capturar exceções genéricas como `Exception` pode ser problemático em um sistema real? Cite um exemplo.

Capturar apenas `Exception` pode ser problemático porque diferentes erros acabam sendo tratados da mesma forma. Isso pode dificultar descobrir qual problema realmente aconteceu e fazer o tratamento correto.

Por exemplo, um programa pode tentar ler um arquivo e depois realizar um cálculo:

```java
try {
    // lê o arquivo
    // realiza um cálculo
} catch (Exception e) {
    System.out.println("Erro ao ler o arquivo.");
}
```

Se ocorrer uma divisão por zero durante o cálculo, o programa ainda mostrará a mensagem "Erro ao ler o arquivo", mesmo que o problema não tenha sido no arquivo. Por isso, quando possível, é melhor tratar exceções mais específicas.
