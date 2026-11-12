package kh.edu.istad.restdemo.service.impl;

import kh.edu.istad.restdemo.domain.Employee;
import kh.edu.istad.restdemo.dto.CreateEmployeeRequest;
import kh.edu.istad.restdemo.dto.EmployeeResponse;
import kh.edu.istad.restdemo.dto.PatchEmployeeRequest;
import kh.edu.istad.restdemo.dto.UpdateEmployeeRequest;
import kh.edu.istad.restdemo.mapper.EmployeeMapper;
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
    private final EmployeeMapper mapper;
    // Removed emailValidator

    @Override
    public List<EmployeeResponse> getAll() {
        List<Employee> employees = repository.findAll();
        return employees.stream()
                .map(mapper::toReponse)
                .toList();
    }
    @Override
    public List<EmployeeResponse> searchByName(String name) {
        if (name == null || name.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Name must not be blank");
        }

        return repository.findByNameContainingIgnoreCase(name)
                .stream()
                .map(mapper::toReponse)
                .toList();
    }
    @Override
    public EmployeeResponse getEmployeeById(Integer id) {
        Employee foundEmployee = repository.findById(id)
                .orElseThrow(
                        () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Employee not found")
                );
        return mapper.toReponse(foundEmployee);
    }

    @Override
    public EmployeeResponse createEmployee(CreateEmployeeRequest employeeRequest) {
        if (repository.existsByEmail(employeeRequest.email())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Email already exists"
            );
        }

        Employee employee = mapper.fromCreateEmployeeRequest(employeeRequest);
        employee.setIsActive(Boolean.TRUE);
        repository.save(employee);
        return mapper.toReponse(employee);
    }

    @Override
    public List<EmployeeResponse> searchEmployee(String employee) {
        List<Employee> employees = repository
                .findByNameContainingIgnoreCase(employee);

        return employees
                .stream()
                .map(mapper::toReponse)
                .toList();
    }

    @Override
    public EmployeeResponse patchEmployee(Integer id, PatchEmployeeRequest request) {
        Employee employee = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Employee not found"));

        if (request.email() != null
                && !request.email().equalsIgnoreCase(employee.getEmail())
                && repository.existsByEmail(request.email())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already exists");
        }

        mapper.patchEmployee(request, employee);
        return mapper.toReponse(repository.save(employee));
    }

    @Override
    public void deleteEmployee(Integer id) {
        if (!repository.existsById(id)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Employee with id " + id + " not found"
            );
        }
        repository.deleteById(id);
    }

}