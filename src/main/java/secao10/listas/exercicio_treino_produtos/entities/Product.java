package secao10.listas.exercicio_treino_produtos.entities;

public class Product {

    private Integer id;
    private String name;
    private Double price;

    public Product(String name, Integer id, Double price){
        this.name = name;
        this.id = id;
        this.price = price;

    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public void applyDiscount(double percentage){
         price -= (price * percentage) / 100;
    }

    @Override
    public String toString() {
        return id + " - " + name + " - " + "R$ " + String.format("%.2f", price);
    }
 
}
