package kh.edu.istad.restdemo.repository;

import kh.edu.istad.restdemo.domain.Employee;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, UUID> {

    boolean existsByEmail(String email);

    // Req 1: search by name OR email (case-insensitive partial match)
    List<Employee> findByNameContainingIgnoreCaseOrEmailContainingIgnoreCase(String name, String email);

    // Req 3: paginated employees by department
    Page<Employee> findByDepartmentId(UUID departmentId, Pageable pageable);

    // Req 5: statistics
    long countByDepartmentId(UUID departmentId);

    long countByDepartmentIdAndIsActiveTrue(UUID departmentId);

    @Query("SELECT AVG(e.salary) FROM Employee e WHERE e.department.id = :departmentId")
    BigDecimal findAvgSalaryByDepartmentId(UUID departmentId);
}
