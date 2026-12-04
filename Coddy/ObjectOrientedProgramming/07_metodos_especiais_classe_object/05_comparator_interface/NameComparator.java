import java.util.Comparator;

// TODO: Implemente a interface Comparator&lt;Employee&gt;
class NameComparator implements Comparator<Employee> {
    
    // TODO: Implemente o método compare()
    // Ordene por nome em ordem CRESCENTE (A a Z)
    // Dica: Use o método compareTo() de String
    @Override
    public int compare(Employee e1, Employee e2) {
        // TODO: Implemente este método
        return e1.getName().compareTo(e2.getName());
    }
}
