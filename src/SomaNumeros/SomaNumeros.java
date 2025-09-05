package SomaNumeros;

import java.util.Scanner;

public class SomaNumeros {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        // Solicitar os números ao usuário
        System.out.print("Digite o primeiro número inteiro: ");
        int numero1 = entrada.nextInt();

        System.out.print("Digite o segundo número inteiro: ");
        int numero2 = entrada.nextInt();

        // Realizar a soma
        int soma = numero1 + numero2;

        // Exibir o resultado
        System.out.println("A soma de " + numero1 + " + " + numero2 + " = " + soma);

        entrada.close();
    }
}
