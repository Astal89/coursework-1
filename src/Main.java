public class Main {
    void main() {
        System.out.println("******** Добавление 11-ти сотрудников в книгу:");
        EmployeeBook book = new EmployeeBook();
        System.out.println(book.addEmployee(new Employee("Петров", "Иван", "Васильевич", 1, 100)));
        System.out.println(book.addEmployee(new Employee("Сидорова", "Мария", "Алексеевна", 2, 200)));
        System.out.println(book.addEmployee(new Employee("Иванов", "Сергей", "Дмитриевич", 3, 400)));
        System.out.println(book.addEmployee(new Employee("Козлова", "Анна", "Павловна", 4, 130)));
        System.out.println(book.addEmployee(new Employee("Смирнов", "Дмитрий", "Николаевич", 5, 350)));
        System.out.println(book.addEmployee(new Employee("Васильева", "Екатерина", "Юрьевна", 4, 440)));
        System.out.println(book.addEmployee(new Employee("Голубков", "Данил", "Алексеевич", 2, 200)));
        System.out.println(book.addEmployee(new Employee("Васечкин", "Петр", "Дмитриевич", 3, 400)));
        System.out.println(book.addEmployee(new Employee("Волкова", "Александра", "Витальевич", 4, 130)));
        System.out.println(book.addEmployee(new Employee("Соловьев", "Евгений", "Николаевич", 5, 350)));
        System.out.println(book.addEmployee(new Employee("Воробьев", "Иван", "Юрьевич", 4, 440)));

        System.out.println("******** Печать списка всех сотрудников:");
        book.printEmployeesList();

        System.out.println("******** Расчет средней зарплаты:");
        System.out.println("Средняя зарплата по всем сотрудникам: " + book.getAverageSalary());

        System.out.println("******** Вывод информации по налогам:");
        book.printTaxesInfo("PROGRESSIVE");

        System.out.println("******** Индексация зарпалты для сотрудников из отдела 4:");
        book.indexSalary(4, 10);

        System.out.println("******** Вывод списка всех сотрудников после индексации зарплаты:");
        book.printEmployeesList();

        System.out.println("******** Вывод первого сотрудника с зарплатой больше чем указано в аргументе:");
        book.printFirstEmployeeWithSalaryAbove(4, 150);

        System.out.println("******** Вывод n сотрудников зарплатой меньше чем указано в аргументе:");
        book.printEmployeesWithSalaryLessThan(200, 3);

        System.out.println("******** Проверить есть ли такой сотрудник в книге с точки зрения бух. учета:");
        Employee employee = new Employee("Соколов", "Сокол", "Сокольевич", 7, 143);
        if (book.hasEmployee(employee)) {
            System.out.println("С точки зрения бух. учета, сотрудник есть в книге.");
        } else {
            System.out.println("С точки зрения бух. учета, такого сотрудника в книге нет.");
        }

        System.out.println("******** Получить сотрудника по ID:");
        int id = 5;
        employee = book.getEmployeeById(id);
        if (employee != null) {
            System.out.println("Сотрудник с id = " + id + " найден:");
            System.out.println(employee);
        } else {
            System.out.println("Сотрудник с id = " + id + " не найден.");
        }
    }
}
