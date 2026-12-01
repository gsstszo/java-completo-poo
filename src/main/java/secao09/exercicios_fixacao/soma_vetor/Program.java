package secao09.exercicios_fixacao.soma_vetor;

import java.util.Scanner;

public class Program {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("How many numbers will do enter? ");
        int n = sc.nextInt();

        double vect[] = new double[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter the number: ");
            vect[i] = sc.nextDouble();
        }

        double soma = 0;
        for (int i = 0; i < vect.length; i++) {
            soma = soma + vect[i];
        }

        System.out.print("VALORES: ");

        for (int i = 0; i < vect.length; i++) {
            System.out.printf("%.2f ", vect[i]);
        }

        double media = soma / n;
        System.out.println();
        System.out.printf("Media: %.2f", media);
        System.out.println();
        System.out.println("Soma " + soma);

        sc.close();
    }

}
