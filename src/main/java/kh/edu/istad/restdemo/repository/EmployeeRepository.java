package kh.edu.istad.restdemo.repository;

import kh.edu.istad.restdemo.domain.Employee;
import kh.edu.istad.restdemo.dto.EmployeeResponse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Integer> {


    boolean existsByEmail(String email);

    List<Employee> findByNameContainingIgnoreCase(String name);

    <T> ScopedValue<T> removeById(Integer id);
}