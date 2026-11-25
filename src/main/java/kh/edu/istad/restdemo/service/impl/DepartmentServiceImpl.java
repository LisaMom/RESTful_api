package kh.edu.istad.restdemo.service.impl;

import kh.edu.istad.restdemo.domain.Department;
import kh.edu.istad.restdemo.dto.EmployeeResponse;
import kh.edu.istad.restdemo.dto.department.CreateDepartmentRequest;
import kh.edu.istad.restdemo.dto.department.DepartmentResponse;
import kh.edu.istad.restdemo.dto.department.DepartmentStatisticsResponse;
import kh.edu.istad.restdemo.mapper.DepartmentMapper;
import kh.edu.istad.restdemo.mapper.EmployeeMapper;
import kh.edu.istad.restdemo.repository.DepartmentRepository;
import kh.edu.istad.restdemo.repository.EmployeeRepository;
import kh.edu.istad.restdemo.service.DepartmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentRepository departmentRepository;
    private final EmployeeRepository employeeRepository;
    private final DepartmentMapper departmentMapper;
    private final EmployeeMapper employeeMapper;

    private Department findOrThrow(UUID id) {
        return departmentRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Department not found with id: " + id));
    }

    @Override
    public List<DepartmentResponse> getAllDepartment() {
        return departmentRepository.findAll()
                .stream()
                .map(departmentMapper::toResponse)
                .toList();
    }

    @Override
    public DepartmentResponse getDepartmentById(UUID id) {
        return departmentMapper.toResponse(findOrThrow(id));
    }

    @Override
    public DepartmentResponse createDepartment(CreateDepartmentRequest request) {
        Department department = departmentMapper.fromCreateDepartmentRequest(request);
        department.setActive(true);
        return departmentMapper.toResponse(departmentRepository.save(department));
    }


    @Override
    public DepartmentResponse updateStatus(UUID id, Boolean status) {

        Department department = findOrThrow(id);

        department.setActive(status);

        Department updatedDepartment =
                departmentRepository.save(department);

        return departmentMapper.toResponse(updatedDepartment);
    }

    @Override
    public Page<EmployeeResponse> getEmployeesByDepartment(
            UUID departmentId, int page, int size, String sortBy, String direction) {

        // Validate department exists
        findOrThrow(departmentId);

        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        return employeeRepository
                .findByDepartmentId(departmentId, pageable)
                .map(employeeMapper::toReponse);
    }

    @Override
    public DepartmentStatisticsResponse getDepartmentStatistics(UUID departmentId) {
        Department department = findOrThrow(departmentId);

        long total  = employeeRepository.countByDepartmentId(departmentId);
        long active = employeeRepository.countByDepartmentIdAndIsActiveTrue(departmentId);
        BigDecimal avgSalary = employeeRepository.findAvgSalaryByDepartmentId(departmentId);

        return new DepartmentStatisticsResponse(
                department.getId(),
                department.getName(),
                total,
                active,
                avgSalary != null ? avgSalary : BigDecimal.ZERO
        );
    }
}
