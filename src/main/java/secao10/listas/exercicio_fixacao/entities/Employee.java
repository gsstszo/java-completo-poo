package secao10.listas.exercicio_fixacao.entities;

public class Employee {
    private String name;
    private Integer id;
    private Double salary;

    public Employee(String name, int id, double salary) {
        this.name = name;
        this.id = id;
        this.salary = salary;

    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }
    
    public Double getSalary() {
        return salary;
    }

    public void salaryIncrease(double percentage) {
        salary += (salary * percentage) / 100;
    }

    @Override
    public String toString() {
        return id + ", " + name + ", " + String.format("%.2f", salary);

    }

}
