package org.example;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Main {


    public static void main(String[] args) {
        int carteira;
        carteira = deposito();
        while(carteira > 0) {
            var qtdLinha = apostaEmLinha();
            int valorDaAposta = aposta(carteira, qtdLinha);
            carteira -= qtdLinha * valorDaAposta;

            Map<Integer, List<String>> resultadoMaquina = rodaMaquina();
            printResultado(resultadoMaquina);
            int ganhos = calculaGanhos(resultadoMaquina, qtdLinha, valorDaAposta);
            carteira += ganhos;
            System.out.println("Total da carteira: " + carteira);

            System.out.println("S quiser parar digite 'parar', se não digite qualquer coisa: ");
            if (parar()) {
                System.out.println("Jogo finalizado com " + carteira + " na carteira");
                break;
            }
        }

    }

    public static boolean parar() {
        try {
            Scanner scanner = new Scanner(System.in);
            if (scanner.nextLine().trim().equalsIgnoreCase("parar")) return true;
        } catch (Exception e) {
            System.out.println("Deu ruim para tentar parar");
        }
        return false;
    }

    static Map<String, Integer> valorPorSimbolo = Map.of(
            "A", 5,
            "B", 3,
            "C", 2,
            "D", 1
    );

    static Map<String, Integer> qtdSimbolosPorColuna = Map.of(
            "A", 1,
            "B", 3,
            "C", 4,
            "D", 6
    );
    static int nrColunas = 3;
    static int nrLinhas = 3;

    public static int calculaGanhos(Map<Integer, List<String>> linhaPorLinhas, int qtdLinhasApostadas, int aposta) {
        List<String> ganhos = new ArrayList<>();
        for (int linha = 0; linha < qtdLinhasApostadas; linha++) {
            List<String> simbolos = linhaPorLinhas.get(linha);
            boolean ganhou = simbolos.stream().allMatch(l -> l.equals(simbolos.get(0)));
            if (ganhou) {
                String ganho = simbolos.get(linha);
                System.out.println("Ganhou na linha " + (linha + 1) + " simbolo: " + ganho);
                ganhos.add(ganho);
            }
        }

        return ganhos.stream()
                .mapToInt(simbolo -> {
                    int ganhou = valorPorSimbolo.get(simbolo) * aposta;
                    System.out.println("Ganhou: " + valorPorSimbolo.get(simbolo) + " vezes " + aposta);
                    return ganhou;
                })
                .sum();
    }

    public static void printResultado(Map<Integer, List<String>> linhaPorLinhas) {
        StringBuilder sb = new StringBuilder();
        for (Integer linha : linhaPorLinhas.keySet()) {
            sb.append("Linha: " + (linha + 1))
                    .append(" [ ");
            List<String> linhas = linhaPorLinhas.get(linha);

            for (int i = 0; i < linhas.size(); i++) {
                sb.append(linhas.get(i));

                if (i == linhas.size() - 1) {
                    sb.append(" ]")
                            .append("\n");
                } else {
                    sb.append(" | ");
                }
            }
        }
        System.out.println(sb);

    }

    public static Map<Integer, List<String>> rodaMaquina() {
        List<String> totalSimbolos = new ArrayList<>();
        qtdSimbolosPorColuna.forEach((k, v) -> {
            for (int i = 0; i < v; i++) {
                totalSimbolos.add(k);
            }
        });

        Map<Integer, List<String>> colunaPorLinhas = new HashMap<>();
        for (int j = 0; j < nrLinhas; j++) {

            int max = totalSimbolos.size() - 1;

            List<String> linhas = new ArrayList<>();
            for (int i = 0; i < nrColunas; i++) {
                var random = (int) ((Math.random() * max) + 0);
                linhas.add(totalSimbolos.get(random));
            }
            colunaPorLinhas.put(j, linhas);
        }

        return colunaPorLinhas;
    }

    public static int aposta(int carteira, int qtdLinhas) {
        int valor;
        while (true) {
            try {
                System.out.println("Quanto gostaria de apostar em cada linha?");
                Scanner scanner = new Scanner(System.in);
                if (scanner.hasNextInt()) {
                    valor = scanner.nextInt();
                    if (valor <= 0) {
                        System.out.println("Aposta inválida: aposta deve ser maior que 0");
                        continue;
                    } else if ((valor * qtdLinhas) > carteira) {
                        System.out.println("Aposta inválida: valor da aposta maior que valor da carteira");
                        continue;
                    }
                    System.out.println("Aposta realizada no valor de: " + valor + " para " + qtdLinhas + " linha(s)");
                    System.out.println("Total da aposta: " + (valor * qtdLinhas));
                    break;
                }
            } catch (Exception e) {
                System.out.println("Erro ao fazer aposta por linha.");
            }
        }
        return valor;
    }

    public static int apostaEmLinha() {
        int apostaLinha;
        while (true) {
            try {
                System.out.println("Em quantas linhas deseja apostar? Maximo de 3, minimo de 1");
                Scanner scanner = new Scanner(System.in);
                if (scanner.hasNextInt()) {
                    apostaLinha = scanner.nextInt();
                    if (apostaLinha <= 0 || apostaLinha > 3) {
                        System.out.println("Valor inválido deve estar entre 1 e 3");
                        continue;
                    }
                    System.out.println("Aposta feita em " + apostaLinha + " linha(s)");
                    break;
                }

            } catch (Exception e) {
                System.out.println("Erro ao apostar: " + e.getMessage());
            }
        }
        return apostaLinha;
    }

    public static int deposito() {
        int valor;
        while (true) {
            try {
                System.out.println("Digite o valor do depósito:");
                Scanner scanner = new Scanner(System.in);
                if (scanner.hasNextInt()) {
                    valor = scanner.nextInt();
                    if (valor < 0) {
                        System.out.println("Valor inválido, deve ser um numero positivo");
                        continue;
                    }
                    System.out.println("Depósito de R$" + valor + " realizado com sucesso.");
                    break;
                }
                System.out.println("Valor inválido, deve ser um numero inteiro");
            } catch (Exception e) {
                System.out.println("Erro ao realizar o depósito: " + e.getMessage());
            }
        }
        return valor;
    }


}
