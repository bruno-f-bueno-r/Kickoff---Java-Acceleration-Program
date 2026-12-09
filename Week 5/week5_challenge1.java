void main() {
    ArrayList<Employee> employees = new ArrayList<>();
    Employee employee1 = new Employee(325, "Alice", "Software Developer", "Finance", 25, 700);
    Employee employee2 = new Employee(556, "Bob", "DevOps Engineer", "Finance", 28, 600);
    Employee employee3 = new Employee(120, "Charlie", "Microsoft Azure Container Manager", "IT",32, 800);
    Employee employee4 = new Employee(333, "Doug", "Backend Developer", "Supply Chain", 22, 850);

    employees.add(employee1);
    employees.add(employee2);
    employees.add(employee3);
    employees.add(employee4);

    List<Employee> sorted_emp = employees.stream().sorted(Comparator.comparing(Employee::getSalary).reversed()).toList();
    IO.println("Highest Salary: $" + String.format("%.2f", sorted_emp.getFirst().getSalary()));
    IO.println("Name of Employee: " + sorted_emp.getFirst().getName());
}