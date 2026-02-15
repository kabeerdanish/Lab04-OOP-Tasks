package lab04;

class Employee {
    int empId;
    String empName;
    String empJob;
    int empSalary;

    Employee(int id, String name, String job, int salary) {
        empId = id;
        empName = name;
        empJob = job;
        empSalary = salary;
    }

    Employee(Employee original) {
        empId = original.empId;
        empName = original.empName;
        empJob = original.empJob;
        empSalary = original.empSalary;
    }

    void display() {
        System.out.println("Employee ID: " + empId);
        System.out.println("Employee Name: " + empName);
        System.out.println("Job: " + empJob);
        System.out.println("Salary: " + empSalary);
        System.out.println();
    }

    public static void main(String[] args) {

        Employee emp1 = new Employee(101, "Ali", "Tester", 30000);
        Employee emp2 = new Employee(emp1);

        System.out.println("Original Employee Details:");
        emp1.display();

        System.out.println("Copied Employee Details:");
        emp2.display();

        emp2.empId = 102;
        emp2.empName = "Sara";
        emp2.empJob = "Developer";
        emp2.empSalary = 50000;

        System.out.println("Original Employee After Copy Modified:");
        emp1.display();

        System.out.println("Copied Employee After Modification:");
        emp2.display();
    }
}

