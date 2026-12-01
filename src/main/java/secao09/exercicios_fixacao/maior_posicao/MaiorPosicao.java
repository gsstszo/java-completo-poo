package secao09.exercicios_fixacao.maior_posicao;

import java.util.Locale;
import java.util.Scanner;

public class MaiorPosicao {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int position = 0;

        System.out.print("Quantos numeros voce vai digitar? ");
        int n = sc.nextInt();

        double[] vect = new double[n];

        for (int i = 0; i < vect.length; i++) {
            System.out.print("Digite um numero: ");
            vect[i] = sc.nextDouble();
        }

        double maior = vect[0];
        for (int i = 1; i < vect.length; i++) {
            if (vect[i] > maior) {
                maior = vect[i];
                position = i;
            }

        }

        System.out.println("Maior valor = " + maior);
        System.out.println("Posicao do maior valor = " + position);

        sc.close();
    }

}
