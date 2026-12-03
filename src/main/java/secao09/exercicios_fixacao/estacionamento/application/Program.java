package secao09.exercicios_fixacao.estacionamento.application;

import java.util.Locale;
import java.util.Scanner;
import secao09.exercicios_fixacao.estacionamento.entities.Car;

public class Program {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        Car[] cars = new Car[8];

        System.out.print("Quantos carros vao estacionar? ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            sc.nextLine();
            System.out.println("Carro: #" + (i + 1));
            System.out.print("Modelo: ");
            String modelo = sc.nextLine();
            System.out.print("Placa: ");
            String placa = sc.next();
            System.out.print("Horas: ");
            int horas = sc.nextInt();
            System.out.print("Vaga (0 a 7): ");
            int vaga = sc.nextInt();
            cars[vaga] = new Car(modelo, placa, horas);

        }

        double total = 0.0;
        System.out.println("Vagas ocupadas: ");
        for (int i = 0; i < cars.length; i++) {
            if (cars[i] != null) {
                System.out.println(i + ":" + cars[i]);
                 total += cars[i].totalPrice();

            }

        }
        System.out.println();
        System.out.printf("Total arrecadado: R$ %.2f", total);

        sc.close();
    }

}
