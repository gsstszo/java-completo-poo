package secao09.exercicios_fixacao.negativos;

import java.util.Locale;
import java.util.Scanner;

public class Program {

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.println("How many numbers will you enter?");
        int n = sc.nextInt();
        
        int vect[] = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("enter a number: ");
            vect[i] = sc.nextInt();
        }

        System.out.println("negative numbers: ");

        for (int i = 0; i < vect.length; i++) {
            if (vect[i] < 0) {
                System.out.printf("%d\n", vect[i]);
            }
            
        }

        sc.close();
    }
}
