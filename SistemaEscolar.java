package primeiraavaliacao;

import java.util.Scanner;
import java.text.DecimalFormat;

public class SistemaEscolar {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        DecimalFormat df = new DecimalFormat("#.##"); // formata as médias

        double[] notas = new double[8]; // array para armazenar as 8 notas

        System.out.println("=== Sistema Escolar ===");

        // Recebe as 8 notas do usuário
        for (int i = 0; i < 8; i++) {
            System.out.print("Digite a nota do " + (i + 1) + "º Bimestre: ");
            notas[i] = scanner.nextDouble();
        }

        // Calcula médias semestrais
        double media1Semestre = (notas[0] + notas[1] + notas[2] + notas[3]) / 4;
        double media2Semestre = (notas[4] + notas[5] + notas[6] + notas[7]) / 4;

        // Calcula média final
        double mediaFinal = 0;
        for (int i = 0; i < 8; i++) {
            mediaFinal += notas[i];
        }
        mediaFinal /= 8;

        // Exibe os resultados de forma organizada
        System.out.println("\n=== Resultados ===");
        System.out.println("Práticas");

        // 1º Semestre
        System.out.println("1º Bimestre: " + df.format(notas[0]));
        System.out.println("2º Bimestre: " + df.format(notas[1]));
        System.out.println("3º Bimestre: " + df.format(notas[2]));
        System.out.println("4º Bimestre: " + df.format(notas[3]));
        System.out.println("1º Semestre: " + df.format(media1Semestre));
        System.out.println("----------------------");

        // 2º Semestre
        System.out.println("5º Bimestre: " + df.format(notas[4]));
        System.out.println("6º Bimestre: " + df.format(notas[5]));
        System.out.println("7º Bimestre: " + df.format(notas[6]));
        System.out.println("8º Bimestre: " + df.format(notas[7]));
        System.out.println("2º Semestre: " + df.format(media2Semestre));
        System.out.println("----------------------");

        // Média final
        System.out.println("Média Final: " + df.format(mediaFinal));

        scanner.close();
    }
}


