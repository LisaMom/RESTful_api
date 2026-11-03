package kh.edu.istad.restdemo.mapper;

import kh.edu.istad.restdemo.domain.Employee;
import kh.edu.istad.restdemo.dto.CreateEmployeeRequest;
import kh.edu.istad.restdemo.dto.EmployeeResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface EmployeeMapper {
//    Map from Domain to DTO
    EmployeeResponse toReponse(Employee employee);

//    Map from DTO to Domain
    EmployeeResponse fromCreateEmployeeRequest(CreateEmployeeRequest employeeRequest);



}
