package secao09.exercicios_fixacao.mais_velho;

import java.util.Locale;
import java.util.Scanner;

public class MaisVelho {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.print("Quantas pessoas voce vai digitar? ");
        int n = sc.nextInt();

        String[] name = new String[n];
        int[] age = new int[n];

        for (int i = 0; i < age.length; i++) {
            System.out.println("Dados da " + (i + 1) + "a pessoa: ");
            sc.nextLine();
            System.out.print("Name: ");
            name[i] = sc.nextLine();
            System.out.print("Age: ");
            age[i] = sc.nextInt();
        }

        int maiorIdade = age[0];
        int maiorPosicao = 0;
        for (int i = 1; i < age.length; i++) {
            if (age[i] > maiorIdade) {
                maiorIdade = age[i];
                maiorPosicao = i;

            }

        }
        System.out.println("Pessoa mais velha: " + name[maiorPosicao]);

        sc.close();
    }

}
