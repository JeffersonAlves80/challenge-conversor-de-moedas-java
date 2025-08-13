package main;

import model.CurrencyConverter;
import model.ExchangeRateAPI;
import org.json.JSONObject;

import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        try {
            JSONObject exchangeData = ExchangeRateAPI.getExchangeRates();
            CurrencyConverter converter = new CurrencyConverter(exchangeData);

            Scanner scanner = new Scanner(System.in);
            int option;

            do {
                showMenu();
                option = scanner.nextInt();

                if (option != 0) {
                    processOption(option, converter, scanner);
                }
            } while (option != 0);

            scanner.close();
            System.out.println("Programa encerrado.");

        } catch (Exception e) {
            System.err.println("Erro: " + e.getMessage());
        }
    }

    private static void showMenu() {
        System.out.println("\n*** Conversor de Moedas ***");
        System.out.println("1) Dólar → Peso Argentino");
        System.out.println("2) Peso Argentino → Dólar");
        System.out.println("3) Dólar → Real Brasileiro");
        System.out.println("4) Real Brasileiro → Dólar");
        System.out.println("5) Dólar → Peso Colombiano");
        System.out.println("6) Peso Colombiano → Dólar");
        System.out.println("7) Dólar → Euro");
        System.out.println("8) Euro → Dólar");
        System.out.println("0) Sair");
        System.out.print("Escolha uma opção: ");
    }

    private static void processOption(int option, CurrencyConverter converter, Scanner scanner) {
        String from, to;
        double amount;

        switch (option) {
            case 1: from = "USD"; to = "ARS"; break;
            case 2: from = "ARS"; to = "USD"; break;
            case 3: from = "USD"; to = "BRL"; break;
            case 4: from = "BRL"; to = "USD"; break;
            case 5: from = "USD"; to = "COP"; break;
            case 6: from = "COP"; to = "USD"; break;
            case 7: from = "USD"; to = "EUR"; break;
            case 8: from = "EUR"; to = "USD"; break;
            default:
                System.out.println("Opção inválida!");
                return;
        }

        System.out.print("Digite o valor: ");
        amount = scanner.nextDouble();

        String result = converter.convert(from, to, amount);
        System.out.printf("\n%s %.2f = %s %s\n", from, amount, to, result);
    }
}