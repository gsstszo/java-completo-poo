package secao09.exercicios_fixacao.numeros_pares;

import java.util.Scanner;

public class NumerosPares {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int quantity = 0;

        System.out.print("Quantos numeros voce vai digitar? ");
        int n = sc.nextInt();

        int[] vect = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Digite um numero: ");
            vect[i] = sc.nextInt();
            if (vect[i] % 2 == 0) {
                quantity++;
            }
        }


        System.out.println("Numeros pares: ");

        for (int i = 0; i < vect.length; i++) {
            if (vect[i] % 2 == 0) {
                System.out.println(vect[i]);
            }
        }

        System.out.println("Quantidade de numeros pares: " + quantity);
        sc.close();
    }

}
