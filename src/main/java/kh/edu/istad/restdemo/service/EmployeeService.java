package kh.edu.istad.restdemo.service;

import kh.edu.istad.restdemo.dto.CreateEmployeeRequest;
import kh.edu.istad.restdemo.dto.EmployeeResponse;
import kh.edu.istad.restdemo.dto.PatchEmployeeRequest;
import kh.edu.istad.restdemo.dto.TransferRequest;

import java.util.List;
import java.util.UUID;

public interface EmployeeService {

    List<EmployeeResponse> getAll();

    // Req 2: detail with department info
    EmployeeResponse getEmployeeById(UUID id);

    EmployeeResponse createEmployee(CreateEmployeeRequest request);

    EmployeeResponse patchEmployee(UUID id, PatchEmployeeRequest request);

    void deleteEmployee(UUID id);

    // Req 1: search by name OR email, case-insensitive partial
    List<EmployeeResponse> searchByKeyword(String keyword);

    // Req 4: transfer employee to another department
    EmployeeResponse transferEmployee(UUID employeeId, TransferRequest request);
}
