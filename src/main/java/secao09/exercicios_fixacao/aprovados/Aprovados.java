package secao09.exercicios_fixacao.aprovados;

import java.util.Locale;
import java.util.Scanner;

public class Aprovados {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.print("Quantos alunos serao digitados: ");
        int n = sc.nextInt();

        String[] nome = new String[n];
        double[] notas1 = new double[n];
        double[] notas2 = new double[n];

        for (int i = 0; i < nome.length; i++) {

            System.out.println("Digite nome, primeira e segunda nota do " + (i + 1) + "o aluno");
            sc.nextLine();
            System.out.print("aluno: ");
            nome[i] = sc.nextLine();
            notas1[i] = sc.nextDouble();
            notas2[i] = sc.nextDouble();

        }

        System.out.println("Alunos aprovados: ");
        for (int i = 0; i < notas1.length; i++) {
            if ((notas1[i] + notas2[i]) / 2 >= 6.0) {
                System.out.println(nome[i]);

            }
        }

        sc.close();
    }

}
