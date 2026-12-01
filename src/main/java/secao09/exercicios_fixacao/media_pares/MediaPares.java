package secao09.exercicios_fixacao.media_pares;

import java.util.Locale;
import java.util.Scanner;

public class MediaPares {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int soma, contarPares;
        double media;

        System.out.print("Quantos elementos vai ter o vetor? ");
        int n = sc.nextInt();

        int[] vect = new int[n];

        soma = 0;
        contarPares = 0;
        for (int i = 0; i < vect.length; i++) {
            System.out.print("Digite um numero: ");
            vect[i] = sc.nextInt();
            if (vect[i] % 2 == 0) {
                soma += vect[i];
                contarPares++;
            }
        }

        if (contarPares == 0) {
            System.out.println("Nenhum par");
        } else {
            media =  (double) soma / contarPares;
            System.out.printf("Media dos pares = %.1f\n " + media);

        }
        sc.close();
    }

}
