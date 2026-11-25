package kh.edu.istad.restdemo.service;

import kh.edu.istad.restdemo.dto.EmployeeResponse;
import kh.edu.istad.restdemo.dto.department.CreateDepartmentRequest;
import kh.edu.istad.restdemo.dto.department.DepartmentResponse;
import kh.edu.istad.restdemo.dto.department.DepartmentStatisticsResponse;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.UUID;

public interface DepartmentService {

    List<DepartmentResponse> getAllDepartment();

    DepartmentResponse getDepartmentById(UUID id);

    DepartmentResponse createDepartment(CreateDepartmentRequest request);

    DepartmentResponse updateStatus(UUID id, Boolean status);

    Page<EmployeeResponse> getEmployeesByDepartment(UUID departmentId, int page, int size, String sortBy, String direction);

    DepartmentStatisticsResponse getDepartmentStatistics(UUID departmentId);
}
