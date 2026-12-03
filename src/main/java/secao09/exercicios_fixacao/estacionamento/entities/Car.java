package secao09.exercicios_fixacao.estacionamento.entities;

public class Car {

    private String modelo;
    private String placa;
    private int horas;

    public Car(String modelo, String placa, int horas) {
        this.modelo = modelo;
        this.placa = placa;
        this.horas = horas;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public int getHoras() {
        return horas;
    }

    public void setHoras(int horas) {
        this.horas = horas;
    }

    public double totalPrice() {
        return horas * 10;

    }

    @Override
    public String toString() {
        return modelo + "(" + placa + ")" + " - R$ " + String.format("%.2f", totalPrice());
    }

}
