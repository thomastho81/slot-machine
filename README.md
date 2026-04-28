# Slot Machine - Caça níquel

Projeto simples de caça-niquel em Java para exercitar lógica em java puro.

## Estrutura do projeto

- A versao Java fica em `slot-machine-java/`.
- JDK alvo: 17 (projeto sem build; use `javac`/`java` nessa versao).

## Como rodar

A partir da raiz do workspace:

```
javac "slot-machine-java/src/main/java/thomastho/Main.java"
java -cp "slot-machine-java/src" main.java.thomastho.Main
```

## Regras basicas

- Grelha 3x3 (3 linhas x 3 colunas).
- Simbolos: `A`, `B`, `C`, `D`.
- Peso de sorteio por simbolo (quantidade no pool):
  - `A = 1`, `B = 3`, `C = 4`, `D = 6`.
- Valor por simbolo:
  - `A = 5`, `B = 3`, `C = 2`, `D = 1`.
- Aposta:
  - Escolhe o numero de linhas (1 a 3) e o valor por linha.
  - Custo total da rodada = `qtdLinhas * valorDaAposta`.
- Ganho:
  - Uma linha paga quando os 3 simbolos sao iguais.
  - Ganho por linha = `valorDoSimbolo * valorDaAposta`.
  - Ganho total = soma dos ganhos das linhas apostadas.
- Para sair:
  - Quando solicitado, digite `parar` e pressione Enter.

## Melhorias a serem feitas

- Usar uma estrutura de grelha mais natural, como `String[][]` ou `List<List<String>>`,
  em vez de `Map<Integer, List<String>>`, para garantir ordem e iteracao direta.
- Evitar reconstruir `totalSimbolos` a cada rodada; a lista pode ser precomputada.
- Substituir `String` por `enum` (ex.: `Symbol`) com valor e peso embutidos.
- Representar paylines como uma matriz de posicoes (ex.: `int[][] paylines`) para
  facilitar diagonais e futuras linhas de pagamento.
