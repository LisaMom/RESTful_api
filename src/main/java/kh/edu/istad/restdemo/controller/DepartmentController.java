package kh.edu.istad.restdemo.controller;

import jakarta.validation.Valid;
import kh.edu.istad.restdemo.dto.EmployeeResponse;
import kh.edu.istad.restdemo.dto.department.CreateDepartmentRequest;
import kh.edu.istad.restdemo.dto.department.DepartmentResponse;
import kh.edu.istad.restdemo.dto.department.DepartmentStatisticsResponse;
import kh.edu.istad.restdemo.dto.department.UpdateStatusRequest;
import kh.edu.istad.restdemo.service.DepartmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/departments")
@RequiredArgsConstructor
public class DepartmentController {

    private final DepartmentService departmentService;

    // GET /api/v1/departments
    @GetMapping
    public List<DepartmentResponse> getAllDepartments() {
        return departmentService.getAllDepartment();
    }

    // GET /api/v1/departments/{id}
    @GetMapping("/{id}")
    public DepartmentResponse getDepartmentById(@PathVariable UUID id) {
        return departmentService.getDepartmentById(id);
    }

    // POST /api/v1/departments
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public DepartmentResponse createDepartment(
            @jakarta.validation.Valid @RequestBody CreateDepartmentRequest request) {
        return departmentService.createDepartment(request);
    }

    // PUT /api/v1/departments/{id}/status
    @PutMapping("/{id}/status")
    public DepartmentResponse updateDepartmentStatus(
            @PathVariable UUID id,
            @Valid @RequestBody UpdateStatusRequest request) {

        return departmentService.updateStatus(id, request.status());
    }

    // GET /api/v1/departments/{departmentId}/employees  — Req 3
    @GetMapping("/{departmentId}/employees")
    public Page<EmployeeResponse> getEmployeesByDepartment(
            @PathVariable UUID departmentId,
            @RequestParam(defaultValue = "0")  int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "name") String sortBy,
            @RequestParam(defaultValue = "asc")  String direction) {
        return departmentService.getEmployeesByDepartment(departmentId, page, size, sortBy, direction);
    }

    // GET /api/v1/departments/{departmentId}/statistics  — Req 5
    @GetMapping("/{departmentId}/statistics")
    public DepartmentStatisticsResponse getDepartmentStatistics(@PathVariable UUID departmentId) {
        return departmentService.getDepartmentStatistics(departmentId);
    }
}
