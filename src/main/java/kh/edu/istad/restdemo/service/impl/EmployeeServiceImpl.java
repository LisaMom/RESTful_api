package kh.edu.istad.restdemo.service.impl;

import kh.edu.istad.restdemo.domain.Department;
import kh.edu.istad.restdemo.domain.Employee;
import kh.edu.istad.restdemo.dto.CreateEmployeeRequest;
import kh.edu.istad.restdemo.dto.EmployeeResponse;
import kh.edu.istad.restdemo.dto.PatchEmployeeRequest;
import kh.edu.istad.restdemo.dto.TransferRequest;
import kh.edu.istad.restdemo.mapper.EmployeeMapper;
import kh.edu.istad.restdemo.repository.DepartmentRepository;
import kh.edu.istad.restdemo.repository.EmployeeRepository;
import kh.edu.istad.restdemo.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;
    private final EmployeeMapper mapper;

    // ─── Helper ──────────────────────────────────────────────────────────────

    private Employee findEmployeeOrThrow(UUID id) {
        return employeeRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Employee not found with id: " + id));
    }

    // ─── Req: Get All ────────────────────────────────────────────────────────

    @Override
    public List<EmployeeResponse> getAll() {
        return employeeRepository.findAll()
                .stream()
                .map(mapper::toReponse)
                .toList();
    }

    // ─── Req 2: Get by ID (includes department info via mapper) ───────────────

    @Override
    public EmployeeResponse getEmployeeById(UUID id) {
        return mapper.toReponse(findEmployeeOrThrow(id));
    }

    // ─── Create ──────────────────────────────────────────────────────────────

    @Override
    public EmployeeResponse createEmployee(CreateEmployeeRequest request) {
        if (employeeRepository.existsByEmail(request.email())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already exists");
        }
        Employee employee = mapper.fromCreateEmployeeRequest(request);
        employee.setIsActive(Boolean.TRUE);

        if (request.departmentId() != null) {
            Department department = departmentRepository.findById(request.departmentId())
                    .orElseThrow(() -> new ResponseStatusException(
                            HttpStatus.NOT_FOUND, "Department not found with id: " + request.departmentId()));
            employee.setDepartment(department);
        }

        return mapper.toReponse(employeeRepository.save(employee));
    }

    // ─── Patch ───────────────────────────────────────────────────────────────

    @Override
    public EmployeeResponse patchEmployee(UUID id, PatchEmployeeRequest request) {
        Employee employee = findEmployeeOrThrow(id);

        if (request.email() != null
                && !request.email().equalsIgnoreCase(employee.getEmail())
                && employeeRepository.existsByEmail(request.email())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already exists");
        }

        mapper.patchEmployee(request, employee);
        return mapper.toReponse(employeeRepository.save(employee));
    }

    // ─── Delete ──────────────────────────────────────────────────────────────

    @Override
    public void deleteEmployee(UUID id) {
        if (!employeeRepository.existsById(id)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Employee with id " + id + " not found");
        }
        employeeRepository.deleteById(id);
    }

    // ─── Req 1: Search by name OR email ──────────────────────────────────────

    @Override
    public List<EmployeeResponse> searchByKeyword(String keyword) {
        if (keyword == null || keyword.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Keyword must not be blank");
        }
        return employeeRepository
                .findByNameContainingIgnoreCaseOrEmailContainingIgnoreCase(keyword, keyword)
                .stream()
                .map(mapper::toReponse)
                .toList();
    }

    // ─── Req 4: Transfer employee ─────────────────────────────────────────────

    @Override
    public EmployeeResponse transferEmployee(UUID employeeId, TransferRequest request) {
        Employee employee = findEmployeeOrThrow(employeeId);

        Department targetDept = departmentRepository.findById(request.departmentId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Department not found with id: " + request.departmentId()));

        if (!targetDept.isActive()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Cannot transfer to an inactive department");
        }

        employee.setDepartment(targetDept);
        return mapper.toReponse(employeeRepository.save(employee));
    }
}
