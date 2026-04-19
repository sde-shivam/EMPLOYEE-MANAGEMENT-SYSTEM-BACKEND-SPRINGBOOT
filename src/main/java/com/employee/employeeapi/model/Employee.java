package com.employee.employeeapi.model;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "employees")
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable = false)
    private String name;

    private String designation;

    @Column(nullable = false,unique = true)
    private String email;

    @Column(nullable = false)
    private String location;

}
