package kh.edu.istad.restdemo.mapper;

import kh.edu.istad.restdemo.domain.Employee;
import kh.edu.istad.restdemo.dto.CreateEmployeeRequest;
import kh.edu.istad.restdemo.dto.EmployeeResponse;
import kh.edu.istad.restdemo.dto.PatchEmployeeRequest;
import kh.edu.istad.restdemo.dto.UpdateEmployeeRequest;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring")
public interface EmployeeMapper {

    // Map from Domain to DTO
    EmployeeResponse toReponse(Employee employee);

    // Map from DTO to Domain (Change return type to Employee)
    Employee fromCreateEmployeeRequest(CreateEmployeeRequest employeeRequest);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void patchEmployee(
            PatchEmployeeRequest request, @MappingTarget Employee employee);
}
