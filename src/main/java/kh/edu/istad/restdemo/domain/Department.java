package kh.edu.istad.restdemo.domain;

import jakarta.persistence.*;
import kh.edu.istad.restdemo.dto.EmployeeResponse;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "departments")
public class Department {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    private String name;
    private boolean isActive;

    @OneToMany
    private List<Employee> employees;
}
