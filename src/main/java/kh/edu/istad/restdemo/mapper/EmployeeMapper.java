package kh.edu.istad.restdemo.mapper;

import kh.edu.istad.restdemo.domain.Department;
import kh.edu.istad.restdemo.domain.Employee;
import kh.edu.istad.restdemo.dto.CreateEmployeeRequest;
import kh.edu.istad.restdemo.dto.EmployeeResponse;
import kh.edu.istad.restdemo.dto.PatchEmployeeRequest;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface EmployeeMapper {

    // Map Department -> nested DepartmentInfo inside EmployeeResponse
    @Mapping(target = "id",   source = "id")
    @Mapping(target = "name", source = "name")
    EmployeeResponse.DepartmentInfo toDepartmentInfo(Department department);

    // Map Employee -> EmployeeResponse (department field mapped via toDepartmentInfo)
    @Mapping(target = "department", source = "department")
    EmployeeResponse toReponse(Employee employee);

    // Map CreateEmployeeRequest -> Employee
    @Mapping(target = "id",         ignore = true)
    @Mapping(target = "isActive",   ignore = true)
    @Mapping(target = "department", ignore = true)
    Employee fromCreateEmployeeRequest(CreateEmployeeRequest employeeRequest);

    // Partial update — skip nulls
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id",         ignore = true)
    @Mapping(target = "department", ignore = true)
    void patchEmployee(PatchEmployeeRequest request, @MappingTarget Employee employee);
}
