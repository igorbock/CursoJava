class Employee {
    // TODO: Declare três campos privados:
    // - name (String)
    // - department (String)
    // - salary (double)
    private String name;
    private String department;
    private double salary;
    
    // TODO: Crie um construtor que inicialize todos os campos
    public Employee(String name, String department, double salary) {
        this.name = name;
        this.department = department;
        this.salary = salary;
    }
    
    // TODO: Crie métodos getter para cada campo
    // - getName()
    // - getDepartment()
    // - getSalary()
    public String getName() {
        return this.name;
    }

    public String getDepartment() {
        return this.department;
    }

    public double getSalary() {
        return this.salary;
    }

    // TODO: Sobrescreva toString() para retornar:
    // [name] ([department]) - $[salary]
    @Override
    public String toString() {
        // TODO: Implemente este método
        return this.name + " (" + this.department + ") - $" + this.salary;
    }
}
