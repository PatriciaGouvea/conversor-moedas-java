package br.com.conversor;

import java.util.Scanner;

public class Main {

    // 🔹 LISTA DE MOEDAS PERMITIDAS
    static String[] moedasPermitidas = {
            "ARS", "BOB", "BRL", "CLP", "COP", "USD"
    };

    public static void main(String[] args) {

        Scanner leitura = new Scanner(System.in);

        int opcao = 0; // 🔹 CONTROLE DO MENU

        // 🔁 MENU EM LOOP (FASE 10)
        while (opcao != 2) {

            System.out.println("\n=============================");
            System.out.println("CONVERSOR DE MOEDAS");
            System.out.println("1 - Converter moedas");
            System.out.println("2 - Sair");
            System.out.println("=============================");
            System.out.print("Escolha uma opção: ");

            opcao = leitura.nextInt();

            // 🔹 OPÇÃO 1 — CONVERTER
            if (opcao == 1) {

                System.out.println("\nMoedas disponíveis:");
                for (String moeda : moedasPermitidas) {
                    System.out.println("- " + moeda);
                }

                System.out.print("\nDigite a moeda de origem: ");
                String origem = leitura.next().toUpperCase();

                System.out.print("Digite a moeda de destino: ");
                String destino = leitura.next().toUpperCase();

                if (!moedaValida(origem) || !moedaValida(destino)) {
                    System.out.println("Moeda inválida. Use apenas as moedas listadas.");
                    continue;
                }

                System.out.print("Digite o valor a ser convertido: ");
                double valor = leitura.nextDouble();

                // 🔹 CONSULTA À API
                ConsultaExchangeRate consulta = new ConsultaExchangeRate();
                String taxaString = consulta.buscarConversao(origem, destino);

                double taxa = Double.parseDouble(taxaString);

                // 🔹 CONVERSÃO (FASE 9)
                ConversorMoedas conversor = new ConversorMoedas();
                double convertido = conversor.converter(valor, taxa);

                // 🔹 SAÍDA FORMATADA
                System.out.printf("Valor convertido: %.2f%n", convertido);

            }
            // 🔹 OPÇÃO 2 — SAIR
            else if (opcao == 2) {
                System.out.println("Encerrando o programa...");
            }
            // 🔹 OPÇÃO INVÁLIDA
            else {
                System.out.println("Opção inválida. Tente novamente.");
            }
        }

        leitura.close();
    }

    // 🔹 VALIDAÇÃO DE MOEDA
    public static boolean moedaValida(String moeda) {
        for (String m : moedasPermitidas) {
            if (m.equals(moeda)) {
                return true;
            }
        }
        return false;
    }
}