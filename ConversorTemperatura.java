package primeiraavaliacao;

import java.util.Scanner;
import java.text.DecimalFormat;

public class ConversorTemperatura {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        DecimalFormat df = new DecimalFormat("#.##"); // para formatar os resultados

        System.out.println("=== Conversor de Temperatura ===");

        // Recebe a temperatura em Celsius
        System.out.print("Digite a temperatura em Celsius (°C): ");
        double celsius = scanner.nextDouble();

        // Converte para Fahrenheit
        double fahrenheit = (celsius * 9 / 5) + 32;

        // Converte para Kelvin
        double kelvin = celsius + 273.15;

        // Exibe os resultados
        System.out.println("\n=== Resultados ===");
        System.out.println("Temperatura em Celsius: " + df.format(celsius) + " °C");
        System.out.println("Temperatura em Fahrenheit: " + df.format(fahrenheit) + " °F");
        System.out.println("Temperatura em Kelvin: " + df.format(kelvin) + " K");

        scanner.close();
    }
}

