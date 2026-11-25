package kh.edu.istad.restdemo.controller;

import jakarta.validation.Valid;
import kh.edu.istad.restdemo.dto.CreateEmployeeRequest;
import kh.edu.istad.restdemo.dto.EmployeeResponse;
import kh.edu.istad.restdemo.dto.PatchEmployeeRequest;
import kh.edu.istad.restdemo.dto.TransferRequest;
import kh.edu.istad.restdemo.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/employees")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;

    // GET /api/v1/employees
    @GetMapping
    public List<EmployeeResponse> getAllEmployees() {
        return employeeService.getAll();
    }

    // GET /api/v1/employees/{employeeId}  — Req 2 (dept info included via mapper)
    @GetMapping("/{employeeId}")
    public EmployeeResponse getEmployeeById(@PathVariable UUID employeeId) {
        return employeeService.getEmployeeById(employeeId);
    }

    // GET /api/v1/employees/search?keyword={keyword}  — Req 1
    @GetMapping("/search")
    public List<EmployeeResponse> search(@RequestParam String keyword) {
        return employeeService.searchByKeyword(keyword);
    }

    // POST /api/v1/employees
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EmployeeResponse createEmployee(@Valid @RequestBody CreateEmployeeRequest request) {
        return employeeService.createEmployee(request);
    }

    // PATCH /api/v1/employees/{employeeId}
    @PatchMapping("/{employeeId}")
    public EmployeeResponse patchEmployee(
            @PathVariable UUID employeeId,
            @Valid @RequestBody PatchEmployeeRequest request) {
        return employeeService.patchEmployee(employeeId, request);
    }

    // PATCH /api/v1/employees/{employeeId}/transfer  — Req 4
    @PatchMapping("/{employeeId}/transfer")
    public EmployeeResponse transferEmployee(
            @PathVariable UUID employeeId,
            @Valid @RequestBody TransferRequest request) {
        return employeeService.transferEmployee(employeeId, request);
    }

    // DELETE /api/v1/employees/{employeeId}
    @DeleteMapping("/{employeeId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteEmployee(@PathVariable UUID employeeId) {
        employeeService.deleteEmployee(employeeId);
    }
}
