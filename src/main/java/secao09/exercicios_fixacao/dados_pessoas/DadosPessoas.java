package secao09.exercicios_fixacao.dados_pessoas;

import java.util.Locale;
import java.util.Scanner;

public class DadosPessoas {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int numeroHomens, numerosMulheres;
        double maiorAltura, menorAltura, somaAlturaMulheres;

        System.out.print("Quantas pessoas serao digitadas? ");
        int n = sc.nextInt();

        double[] altura = new double[n];
        char[] genero = new char[n];

        for (int i = 0; i < genero.length; i++) {
            System.out.print("Altura da " + (i + 1) + "a pessoa: ");
            altura[i] = sc.nextDouble();
            System.out.print("Genero da " + (i + 1) + "a pessoa: ");
            genero[i] = sc.next().charAt(0);
        }

        menorAltura = altura[0];
        maiorAltura = altura[0];
        numerosMulheres = 0;
        numeroHomens = 0;
        somaAlturaMulheres = 0;
        for (int i = 0; i < altura.length; i++) {

            if (genero[i] == 'M') {
                numeroHomens++;
            } else {
                numerosMulheres++;
                somaAlturaMulheres += altura[i];
            }
            if (altura[i] > maiorAltura) {
                maiorAltura = altura[i];
            }
            if (altura[i] < menorAltura) {
                menorAltura = altura[i];
            }

        }

        System.out.println("Menor Altura: " + menorAltura);
        System.out.println("Maior Altura: " + maiorAltura);
        System.out.printf("Media das alturas das mulheres = %.2f \n", somaAlturaMulheres / numerosMulheres);
        System.out.println("Numero de homens = " + numeroHomens);

        sc.close();
    }

}
