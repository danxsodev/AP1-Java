package org.example;
import java.util.Scanner;

public class DistanceConverter {
    public static double lerDistancia() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite uma distância em metros: ");
        return scanner.nextDouble();
    }

    public static void mostrarMedidas(double metros) {
        System.out.printf("Distância em mm: %.2f%n", metros * 1000);
        System.out.printf("Distância em cm: %.2f%n", metros * 100);
        System.out.printf("Distância em km: %.2f%n", metros / 1000);

    }

    public static void main(String[] args) {
        double metros = lerDistancia();
        mostrarMedidas(metros);
    }
}
