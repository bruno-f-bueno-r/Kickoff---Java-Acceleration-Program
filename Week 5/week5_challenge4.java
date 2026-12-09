void main() {
    ArrayList<Employee> employees = new ArrayList<>();
    Employee employee1 = new Employee(325, "Alice", "Software Developer", "Finance", 25, 700);
    Employee employee2 = new Employee(556, "Bob", "DevOps Engineer", "Finance", 28, 600);
    Employee employee3 = new Employee(120, "Charlie", "Microsoft Azure Container Manager", "IT",32, 800);
    Employee employee4 = new Employee(120, "Charlie", "Microsoft Azure Container Manager", "IT",32, 800);
    Employee employee5 = new Employee(333, "Doug", "Backend Developer", "Supply Chain", 22, 850);
    Employee employee6 = new Employee(303, "Eliah", "DevOps Engineer", "IT", 33, 500);
    Employee employee7 = new Employee(325, "Alice", "Software Developer", "Finance", 25, 700);
    Employee employee8 = new Employee(300, "Hernan", "Data Scientist", "Sales", 20, 880);
    Employee employee9 = new Employee(300, "Hernan", "Data Scientist", "Sales", 20, 880);

    employees.add(employee1);
    employees.add(employee2);
    employees.add(employee3);
    employees.add(employee4);
    employees.add(employee5);
    employees.add(employee6);
    employees.add(employee7);
    employees.add(employee8);
    employees.add(employee9);

    ArrayList<Integer> ids = new ArrayList<>();
    ArrayList<Employee> duplicates = new ArrayList<>();
    employees.forEach(emp -> {
        if(!ids.contains(emp.getID())) ids.add(emp.getID());
        else duplicates.add(emp);
    });

    IO.println("Duplicate Records: ");
    for(Employee dup : duplicates) {
        IO.println("- Name: " + dup.getName());
        IO.println("- Job: " + dup.getJob());
        IO.println("");
    }
}