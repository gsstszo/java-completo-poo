package secao10.listas.exercicio_treino_produtos.application;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;
import secao10.listas.exercicio_treino_produtos.entities.*;;

public class Program {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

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

            Product prod = new Product(name, id, price);

            list.add(prod);
        }

        System.out.print("enter the ID of the product that will receive a discount ");
        int id = sc.nextInt();

        Product productFound = list.stream().filter(x -> id == x.getId()).findFirst().orElse(null);
        if (productFound == null) {
            System.out.println("Product not found!");

        } else {
            System.out.println("enter the discount percentage");
            double percentage = sc.nextDouble();
            productFound.applyDiscount(percentage);
        }

        System.out.println("Remove products with a price above:");
        double priceRemoveProducts = sc.nextDouble();

        list.removeIf(x -> x.getPrice() > priceRemoveProducts);

        for (Product product : list) {
            System.out.println(product);

        }

        sc.close();

    }

}
