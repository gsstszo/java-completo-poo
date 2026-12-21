package secao10.listas.exercicio_fixacao.application;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;
import secao10.listas.exercicio_fixacao.entities.Employee;

public class Program {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        
        List<Employee> list = new ArrayList<>();

        System.out.println("How many employees will be registered ?");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.println("Employee #" + (i + 1));
            System.out.print("Id: ");
            int id = sc.nextInt();

            sc.nextLine();

            System.out.print("Name: ");
            String name = sc.nextLine();

            System.out.print("Salary: ");
            double salary = sc.nextDouble();

            Employee emp = new Employee(name,id,salary);
            
            list.add(emp);
        }

        System.out.print("Enter the employee id that will have salary increase: ");
        int idSalary = sc.nextInt();

        Employee emp = list.stream().filter(x -> idSalary == x.getId()).findFirst().orElse(null);
        if(emp == null){
            System.out.println("This id does not exit!");
        }else{
            System.out.print("Enter the percentage");
            double percentage = sc.nextDouble();
            emp.salaryIncrease(percentage);
        }

        System.out.println("List of employees: ");
        for (Employee employee : list) {
            System.out.println(employee);       
        }
   

        sc.close();
    }
    
}
