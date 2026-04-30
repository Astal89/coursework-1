public class EmployeeBook {
    private Employee[] employees;

    public EmployeeBook() {
        employees = new Employee[10];
    }

    public boolean addEmployee(Employee e) {
        for (int i = 0; i < employees.length; i++) {
            if(employees[i] == null) {
                employees[i] = e;
                return true;
            }
         }
        return false;
    }

    public Employee getEmployeeById(int id) {
        for (Employee e : employees) {
            if(e == null) continue;
            if (e.getId() == id) {
                return e;
            }
        }
        return null;
    }

    // 8.1 Получить список всех сотрудников со всеми данными о них
    public void printEmployeesList() {
        for (Employee e : employees) {
            if (e == null) {
                continue;
            }
            System.out.println(e);
        }
    }

    // 8.2 Подсчитать среднее значение зарплат
    public double getAverageSalary() {
        double totalSalary = 0.0d;
        int employeesCount = 0;
        for (Employee e : employees) {
            if (e == null) continue;
            totalSalary += e.getSalary();
            employeesCount++;
        }
        if(employeesCount == 0) {
            return 0.0d;
        }
        return totalSalary / employeesCount;
    }

    // 8.3 Вывести значения налогов. PROPORTIONAL, PROGRESSIVE
    public void printTaxesInfo(String calculationType) {
        double tax = 0.0d;
        for (Employee e : employees) {
            if (e == null) continue;
            switch (calculationType) {
                case "PROPORTIONAL":
                    tax = e.getSalary() * 0.13d;
                    break;
                case "PROGRESSIVE":
                    if (e.getSalary() <= 150) {
                        tax = e.getSalary() * 0.13d;
                    } else if (e.getSalary() <= 350) {
                        tax = e.getSalary() * 0.17d;
                    } else {
                        tax = e.getSalary() * 0.21d;
                    }
                    break;
                case null:
                default:
                    System.out.println("Метод расчета налогов не определен");
                    return;
            }
            e.printShortInfo();
            System.out.println("Сумма налога: " + tax + " рублей.");
            printSeparator();
        }
    }

    public void indexSalary(int department, int percent) {
        for (Employee e : employees) {
            if (e == null || e.getDepartment() != department) continue;
            int newSalary = e.getSalary() + (e.getSalary() * percent / 100);
            e.setSalary(newSalary);
        }
    }

    public void printFirstEmployeeWithSalaryAbove(int department, double salary) {
        for (int i = 0; i < employees.length; i++) {
            Employee employee = employees[i];
            if (employee == null || employee.getDepartment() != department) continue;
            if (employee.getSalary() > salary) {
                System.out.println("Сотрудник № " + i + ":");
                employee.printShortInfo();
                break;
            }
        }
    }

    public void printEmployeesWithSalaryLessThan(int wage, int employeesCount) {
        int index = 0;
        int count = 0;
        while (index < employees.length) {
            if(count >= employeesCount) break;
            Employee e = employees[index];
            if(e != null && e.getSalary() < wage) {
                e.printShortInfo();
                count++;
            }
            index++;
        }
    }

    public boolean hasEmployee(Employee employee) {
        for (Employee e : employees) {
            if(e == null || employee == null) {
                return false;
            }
            if (e.equals(employee)) {
                return true;
            }
        }
        return false;
    }

    private void printSeparator() {
        System.out.println("---------------------");
    }
}
