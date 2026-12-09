void main() {
    ArrayList<Employee> employees = new ArrayList<>();
    Employee employee1 = new Employee(325, "Alice", "Software Developer", "Finance", 25, 700);
    Employee employee2 = new Employee(556, "Bob", "DevOps Engineer", "Finance", 28, 600);
    Employee employee3 = new Employee(120, "Charlie", "Microsoft Azure Container Manager", "IT",32, 800);
    Employee employee4 = new Employee(333, "Doug", "Backend Developer", "Supply Chain", 22, 850);
    Employee employee5 = new Employee(303, "Eliah", "DevOps Engineer", "IT", 33, 500);
    Employee employee6 = new Employee(238, "Ferdinand", "DevOps Engineer", "Sales", 29, 1050);
    Employee employee7 = new Employee(911, "Geoff", "Sofware Developer", "Finance",31, 910);
    Employee employee8 = new Employee(300, "Hernan", "Data Scientist", "Sales", 20, 880);

    employees.add(employee1);
    employees.add(employee2);
    employees.add(employee3);
    employees.add(employee4);
    employees.add(employee5);
    employees.add(employee6);
    employees.add(employee7);
    employees.add(employee8);

    ArrayList<Double> salaries = new ArrayList<>();
    for(Employee emp : employees) salaries.add(emp.getSalary());
    double sum = salaries.stream().reduce(0.0, Double::sum);
    IO.println("Average Salary: $" + String.format("%.2f", sum / employees.size()));
}