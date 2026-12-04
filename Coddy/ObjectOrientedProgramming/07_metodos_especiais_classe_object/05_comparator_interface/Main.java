import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Leia três funcionários da entrada
        // Formato de cada linha: name,department,salary
        String line1 = scanner.nextLine();
        String line2 = scanner.nextLine();
        String line3 = scanner.nextLine();
        
        // TODO: Faça o parse de cada linha e crie objetos Employee
        // Dica: Use split(",") para separar os valores
        String[] parts1 = line1.split(",");
        String[] parts2 = line2.split(",");
        String[] parts3 = line3.split(",");
        
        // TODO: Crie um ArrayList de funcionários e adicione os três
        ArrayList<Employee> employees = new ArrayList<>();
        employees.add(new Employee(parts1[0], parts1[1], Double.parseDouble(parts1[2])));
        employees.add(new Employee(parts2[0], parts2[1], Double.parseDouble(parts2[2])));
        employees.add(new Employee(parts3[0], parts3[1], Double.parseDouble(parts3[2])));
        
        // TODO: Ordene por salário usando SalaryComparator e imprima cada funcionário
        // Dica: Use Collections.sort(list, comparator)
        Collections.sort(employees, new SalaryComparator());
        for (Employee e : employees) {
            System.out.println(e);
        }
        
        // TODO: Imprima uma linha vazia
        System.out.println();
        
        // TODO: Ordene por nome usando NameComparator e imprima cada funcionário
        Collections.sort(employees, new NameComparator());
        for (Employee e : employees) {
            System.out.println(e);
        }
    }
}
