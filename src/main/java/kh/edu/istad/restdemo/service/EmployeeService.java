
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

    List<EmployeeResponse> searchEmployee(String employee);

    EmployeeResponse patchEmployee(
            Integer id,
            PatchEmployeeRequest request
    );

    void deleteEmployee(Integer id);

    List<EmployeeResponse> searchByName(String name);
}
