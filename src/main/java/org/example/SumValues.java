package org.example;
import java.util.Scanner;

public class SumValues {
    public static int lerNumero(String mensagem) {
        Scanner scanner = new Scanner(System.in);
        System.out.print(mensagem);
        return scanner.nextInt();
    }

    public static void mostrarSoma(int num1, int num2) {
        System.out.println("A soma entre " + num1 + " e " + num2 + " é igual a " + (num1 + num2) + ".");
    }

    public static void main(String[] args) {
        int num1 = lerNumero("Digite um valor: ");
        int num2 = lerNumero("Digite outro valor: ");
        mostrarSoma(num1, num2);
    }
}
