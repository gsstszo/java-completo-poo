package secao10.listas.exercicio_treino_produtos.application;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;
import secao10.listas.exercicio_treino_produtos.entities.*;;

public class Program {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Locale.setDefault(Locale.US);

        System.out.print("How many products would you like to register? ");
        int n = sc.nextInt();

        List<Product> list = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            System.out.println("Product " + "#" + (i + 1));

            System.out.print("Id: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Name: ");
            String name = sc.nextLine();

            System.out.print("Price: ");
            Double price = sc.nextDouble();

            Product prod = new Product(name, null, price);

            list.add(prod);
        }

        System.out.print("enter the ID of the product that will receive a discount ");
        

    }

}
