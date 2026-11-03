package kh.edu.istad.restdemo.domain;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public class Employee {
    private static int nextId = 1;
    private Integer id;
    private String name;
    private String email;
    private BigDecimal salary;
    private LocalDate hireDate;
    private Boolean isActive;

    public Employee(Boolean isActive, LocalDate hireDate, BigDecimal salary, String email, String name) {
        this.isActive = Boolean.TRUE;
        this.hireDate = hireDate;
        this.salary = salary;
        this.email = email;
        this.name = name;
        this.id = nextId++;
    }
}
