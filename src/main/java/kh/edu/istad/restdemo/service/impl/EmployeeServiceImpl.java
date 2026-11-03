package kh.edu.istad.restdemo.service.impl;

import kh.edu.istad.restdemo.domain.Employee;
import kh.edu.istad.restdemo.dto.CreateEmployeeRequest;
import kh.edu.istad.restdemo.dto.EmployeeResponse;
import kh.edu.istad.restdemo.dto.PatchEmployeeRequest;
import kh.edu.istad.restdemo.dto.UpdateEmployeeRequest;
import kh.edu.istad.restdemo.repository.EmployeeRepository;
import kh.edu.istad.restdemo.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor

public class EmployeeServiceImpl implements EmployeeService {
    private final EmployeeRepository repository;


    @Override
    public List<EmployeeResponse> getAll() {
        return repository.getEmployees()
                .stream()
                .map(emp -> new EmployeeResponse(
                        emp.getId(),
                        emp.getName(),
                        emp.getEmail(),
                        emp.getSalary(),
                        emp.getHireDate().atStartOfDay(),
                        emp.getIsActive()
                ))
                .toList();
    }
    @Override
    public EmployeeResponse getEmployeeById(Integer id) {

        Employee emp = repository.getEmployees()
                .stream()
                .filter(employee -> employee.getId().equals(id))
                .findFirst()
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Employee with id: %d not found".formatted(id)
                        )
                );

        return new EmployeeResponse(
                emp.getId(),
                emp.getName(),
                emp.getEmail(),
                emp.getSalary(),
                emp.getHireDate().atStartOfDay(),
                emp.getIsActive()
        );
    }



    @Override
    public EmployeeResponse createEmployee(
            CreateEmployeeRequest employeeRequest
    ) {

        if (checkIfEmailExists(employeeRequest.email())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Email already exists"
            );
        }

        Employee employee = new Employee(
                true,
                employeeRequest.hireDate().toLocalDate(),
                employeeRequest.salary(),
                employeeRequest.email(),
                employeeRequest.name()
        );

        repository.getEmployees().add(employee);

        return new EmployeeResponse(
                employee.getId(),
                employee.getName(),
                employee.getEmail(),
                employee.getSalary(),
                employee.getHireDate().atStartOfDay(),
                employee.getIsActive()
        );
    }

    @Override
    public EmployeeResponse patchEmployee(
            Integer id,
            PatchEmployeeRequest request
    ) {
        Employee emp = repository.findEmployeeById(id);

        if (emp == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Employee with id: %d not found".formatted(id)
            );
        }

        if (request.email() != null
                && !request.email().equalsIgnoreCase(emp.getEmail())
                && checkIfEmailExists(request.email())) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Email already exists"
            );
        }

        if (request.name() != null) {
            emp.setName(request.name());
        }

        if (request.email() != null) {
            emp.setEmail(request.email());
        }

        if (request.salary() != null) {
            emp.setSalary(request.salary());
        }

        if (request.hireDate() != null) {
            emp.setHireDate(request.hireDate().toLocalDate());
        }

        if (request.isActive() != null) {
            emp.setIsActive(request.isActive());
        }

        return toEmployeeResponse(emp);
    }
    @Override
    public EmployeeResponse updateEmployee(
            Integer id,
            UpdateEmployeeRequest request
    ) {

        Employee emp = repository.findEmployeeById(id);

        if (emp == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Employee with id: %d not found".formatted(id)
            );
        }

        if (!emp.getEmail().equalsIgnoreCase(request.email())
                && checkIfEmailExists(request.email())) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Email already exists"
            );
        }

        emp.setName(request.name());
        emp.setEmail(request.email());
        emp.setSalary(request.salary());
        emp.setHireDate(request.hireDate().toLocalDate());
        emp.setIsActive(request.isActive());

        return toEmployeeResponse(emp);
    }

    private EmployeeResponse toEmployeeResponse(Employee emp) {
        return new EmployeeResponse(
                emp.getId(),
                emp.getName(),
                emp.getEmail(),
                emp.getSalary(),
                emp.getHireDate().atStartOfDay(),
                emp.getIsActive()
        );
    }

    @Override
    public void deleteEmployee(Integer id) {

        boolean deleted = repository.deleteEmployeeById(id);

        if (!deleted) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Employee with id: %d not found".formatted(id)
            );
        }
    }



    @Override
    public List<EmployeeResponse> searchByName(String name) {

        if (name == null || name.isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Name must not be blank"
            );
        }

        return repository.getEmployees()
                .stream()
                .filter(emp -> emp.getName()
                        .toLowerCase()
                        .contains(name.toLowerCase()))
                .map(this::toEmployeeResponse)
                .toList();
    }



    private boolean checkIfEmailExists(String email) {
        return repository.getEmployees()
                .stream()
                .anyMatch(emp -> emp.getEmail().equals(email));
    }
}
