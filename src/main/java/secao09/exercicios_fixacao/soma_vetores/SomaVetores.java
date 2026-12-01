package secao09.exercicios_fixacao.soma_vetores;

import java.util.Locale;
import java.util.Scanner;

public class SomaVetores {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.print("Quantos elementos vai ter cada vetor? ");
        int n = sc.nextInt();

        int[] vectA = new int[n];
        int[] vectB = new int[n];
        int[] vectC = new int[n];

        System.out.println("Digite os valores do vetor A: ");
        for (int i = 0; i < vectA.length; i++) { // valor do vetor A
            vectA[i] = sc.nextInt();
        }

        System.out.println("Digite os valores do vetor B: ");
        for (int i = 0; i < vectB.length; i++) { // valor do vetor B
            vectB[i] = sc.nextInt();
        }

        for (int i = 0; i < vectC.length; i++) {
            vectC[i] = vectA[i] + vectB[i];
        }

        System.out.println("Vetor resultante: ");
        for (int i = 0; i < vectC.length; i++) {
            System.out.println(vectC[i]);

        }

        sc.close();
    }

}
