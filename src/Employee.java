public class Employee {
    private static int _id;
    private final int id;
    // имя
    private String firstName;
    // фамилия
    private String lastName;
    // отчество
    private String middleName;
    // отдел
    private int department;
    // зарплата
    private int salary;

    public Employee(String lastName, String firstName, String middleName, int department, int salary) {
        this.id = Employee._id;
        this.lastName = lastName;
        this.firstName = firstName;
        this.middleName = middleName;
        this.department = department;
        this.salary = salary;
        Employee._id++;
    }

    public int getId() {
        return this.id;
    }

    public String getFirstName() {
        return this.firstName;
    }

    public String getLastName() {
        return this.lastName;
    }

    public String getMiddleName() {
        return this.middleName;
    }

    public int getDepartment() {
        return this.department;
    }

    public void setDepartment(int department) {
        this.department = department;
    }

    public int getSalary() {
        return this.salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    @Override
    public boolean equals(Object o) {
        if(o == null || o.getClass() != getClass()) return false;
        if(o == this) return true;
        Employee employee = (Employee) o;
        return employee.salary == this.salary;
    }

    public void printShortInfo() {
        String result = "ФИО: " + this.lastName + " " + this.firstName + " " + this.middleName + ", ";
        result += "Зарплата: " + salary + ";";
        System.out.println(result);
    }

    @Override
    public String toString() {
        String result = "Id: " + this.id + ", ";
        result += "ФИО: " + this.lastName + " " + this.firstName + " " + this.middleName + ", ";
        result += "Отдел: " + this.department + ", ";
        result += "Зарплата: " + salary + ";";
        return result;
    }
}
