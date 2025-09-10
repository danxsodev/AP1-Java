package org.example;
import java.util.Scanner;

public class PredecessorSuccessor {
    public static int lerNumero(String mensagem) {
        Scanner scanner = new Scanner(System.in);
        System.out.print(mensagem);
        return scanner.nextInt();
    }

    public static void mostrarAntecessorSucessor(int numero) {
        System.out.println("O antecessor de " + numero + " é " + (numero - 1));
        System.out.println("O sucessor de " + numero + " é " + (numero + 1));
    }

    public static void main(String[] args) {
        int numero = lerNumero("Digite um número: ");
        mostrarAntecessorSucessor(numero);
    }
}
