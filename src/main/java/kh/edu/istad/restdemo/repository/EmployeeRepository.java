package kh.edu.istad.restdemo.repository;

import kh.edu.istad.restdemo.domain.Employee;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

@Repository
public class EmployeeRepository {

    private final List<Employee> employees;

    public EmployeeRepository() {
        employees = new ArrayList<>();

        Employee emp1 = new Employee(
                true,
                LocalDate.of(2024, 1, 15),
                new BigDecimal("1200.00"),
                "dara@gmail.com",
                "Dara"
        );

        Employee emp2 = new Employee(
                true,
                LocalDate.of(2023, 5, 20),
                new BigDecimal("1500.00"),
                "sokha@gmail.com",
                "Sokha"
        );

        employees.add(emp1);
        employees.add(emp2);
    }

    public Collection<Employee> getEmployees() {
        return employees;
    }

    public Employee findEmployeeById(Integer id) {
        return employees.stream()
                .filter(emp -> emp.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public boolean deleteEmployeeById(Integer id) {
        return employees.removeIf(emp -> emp.getId().equals(id));
    }
}