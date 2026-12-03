package kh.edu.istad.restdemo.config;

import kh.edu.istad.restdemo.domain.Department;
import kh.edu.istad.restdemo.domain.Employee;
import kh.edu.istad.restdemo.repository.DepartmentRepository;
import kh.edu.istad.restdemo.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final DepartmentRepository departmentRepository;
    private final EmployeeRepository employeeRepository;

    @Override
    public void run(String... args) {
        if (departmentRepository.count() == 0) {
            // Seed Departments (UUID is auto-generated)
            Department it = new Department(null, "Information Technology", true, null);
            Department hr = new Department(null, "Human Resources", true, null);
            Department marketing = new Department(null, "Marketing (Inactive)", false, null);

            it = departmentRepository.save(it);
            hr = departmentRepository.save(hr);
            marketing = departmentRepository.save(marketing);


            Employee emp1 = new Employee(
                    null,
                    null,
                    "EMP001",
                    "John Doe",
                    "john.doe@example.com",
                    new BigDecimal("1500.00"),
                    LocalDate.of(2023, 1, 15),
                    Boolean.TRUE,
                    it
            );

            Employee emp2 = new Employee(
                    null,
                    "https://i.pinimg.com/736x/2b/97/23/2b97231b833f3e9b39fa000f7377e11a.jpg",
                    "EMP002",
                    "Jane Smith",
                    "jane.smith@example.com",
                    new BigDecimal("2200.00"),
                    LocalDate.of(2022, 6, 1),
                    Boolean.TRUE,
                    it
            );

            Employee emp3 = new Employee(
                    null,
                    null,
                    "EMP003",
                    "Bob Johnson",
                    "bob.johnson@example.com",
                    new BigDecimal("950.00"),
                    LocalDate.of(2024, 3, 20),
                    Boolean.FALSE,
                    it
            );

            Employee emp4 = new Employee(
                    null,
                    null,
                    "EMP004",
                    "Alice Brown",
                    "alice.brown@example.com",
                    new BigDecimal("1800.00"),
                    LocalDate.of(2021, 11, 10),
                    Boolean.TRUE,
                    hr
            );


            employeeRepository.saveAll(List.of(emp1, emp2, emp3, emp4));
            System.out.println(">>> Sample test data initialized successfully!");
        }
    }
}
