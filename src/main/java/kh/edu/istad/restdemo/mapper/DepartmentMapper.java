package kh.edu.istad.restdemo.mapper;

import kh.edu.istad.restdemo.domain.Department;
import kh.edu.istad.restdemo.dto.department.CreateDepartmentRequest;
import kh.edu.istad.restdemo.dto.department.DepartmentResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface DepartmentMapper {

    @Mapping(target = "isActive", source = "active")
    DepartmentResponse toResponse(Department department);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "active", ignore = true)
    @Mapping(target = "employees", ignore = true)
    Department fromCreateDepartmentRequest(CreateDepartmentRequest departmentRequest);
}