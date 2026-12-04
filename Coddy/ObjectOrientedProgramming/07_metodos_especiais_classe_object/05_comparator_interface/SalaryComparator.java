import java.util.Comparator;

// TODO: Implemente a interface Comparator<Employee>
class SalaryComparator implements Comparator<Employee> {
    
    // TODO: Implemente o método compare()
    // Ordene por salário em ordem DECRESCENTE (mais bem pagos primeiro)
    // Dica: Use Double.compare() para comparação segura
    // Lembre-se: Para ordem decrescente, inverta a comparação
    @Override
    public int compare(Employee e1, Employee e2) {
        // TODO: Implemente este método
        return Double.compare(e2.getSalary(), e1.getSalary());
    }
}
