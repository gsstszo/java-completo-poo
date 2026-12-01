package secao09.exercicios_fixacao.alturas;

import java.util.Locale;
import java.util.Scanner;

public class Alturas {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        double sum, media;

        System.out.print("Quantas pessoas serao digitadas? ");
        int n = sc.nextInt();

        String name[] = new String[n];
        int age[] = new int[n];
        double height[] = new double[n];

        for (int i = 0; i < n; i++) {
            System.out.println("Dados da " + (i + 1) + "a pessoa:");
            sc.nextLine();
            System.out.print("Name: ");
            name[i] = sc.nextLine();
            System.out.print("Age: ");
            age[i] = sc.nextInt();
            System.out.print("Height: ");
            height[i] = sc.nextDouble();
            System.out.println();
        }

        sum = 0;
        for (int i = 0; i < height.length; i++) {
            sum += height[i];
        }

        media = sum / n;
        System.out.printf("Altura media: %.2f\n", media);

        int menores = 0;
        for (int i = 0; i < age.length; i++) {
            if (age[i] < 16) {
                menores++;
            }
        }

        media = ((menores * 100.0) / n); // reutilizei a variavel media pois o codigo so roda uma vez
        System.out.printf("Pessoas com menos de 16 anos: %.2f%% \n", media);

        for (int i = 0; i < age.length; i++) {
            if (age[i] < 16) {
                System.out.println(name[i]);
            }
        }

        sc.close();
    }

}
