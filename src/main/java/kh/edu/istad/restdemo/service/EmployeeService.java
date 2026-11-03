
package kh.edu.istad.restdemo.service;

import kh.edu.istad.restdemo.dto.CreateEmployeeRequest;
import kh.edu.istad.restdemo.dto.EmployeeResponse;
import kh.edu.istad.restdemo.dto.PatchEmployeeRequest;
import kh.edu.istad.restdemo.dto.UpdateEmployeeRequest;

import java.util.List;

public interface EmployeeService {

    List<EmployeeResponse> getAll();

    EmployeeResponse getEmployeeById(Integer id);

    EmployeeResponse createEmployee(CreateEmployeeRequest request);

    EmployeeResponse patchEmployee(
            Integer id,
            PatchEmployeeRequest request
    );

    EmployeeResponse updateEmployee(
            Integer id,
            UpdateEmployeeRequest request
    );

    void deleteEmployee(Integer id);

    List<EmployeeResponse> searchByName(String name);
}
