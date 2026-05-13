import entities.Employee;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
                new Employee("Ana", "TI", 5000.00),
                new Employee("Carlos", "RH", 3000.00),
                new Employee("Maria", "TI", 7000.00),
                new Employee("Joao", "Financeiro", 4000.00),
                new Employee("Pedro", "TI", 6000.00)
        );

        System.out.println("Departamento de TI:");
         employees.stream()
                 .filter(x -> x.getDepartament().equals("TI"))
                 .forEach(System.out::println);

        System.out.println("Nomes dos fucionarios");
        List<String> fucionarios = employees.stream()
                .map(Employee::getName)
                .collect(Collectors.toList());
        for (String p : fucionarios){
            System.out.println(p);
        }


        System.out.println("Calcular Media salarial:");
        double avg = employees.stream()
                .filter(x -> x.getDepartament().equals("TI"))
                .mapToDouble(Employee::getSalary)
                .average()
                .orElse(0.0);

        System.out.println("Media salarial: "+String.format("%.2f", avg));

        System.out.println("Ordenar por Salario:");
        employees.stream()
                .sorted(Comparator.comparing(Employee::getSalary).reversed())
                .map(Employee::getName)
                .forEach(System.out::println);

        System.out.println("Verifica se existe salario maior que 6k");
            boolean existe = employees.stream()
                    .anyMatch(x -> x.getSalary() >= 6500.00);
        System.out.println(existe);



    }
}