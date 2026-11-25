package kh.edu.istad.restdemo.repository;

import kh.edu.istad.restdemo.domain.Department;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface DepartmentRepository
        extends JpaRepository<Department, UUID> {
}