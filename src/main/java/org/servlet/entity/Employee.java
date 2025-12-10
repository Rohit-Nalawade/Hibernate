package org.servlet.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "ManyToManyEmployee")
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "E_Id")
    private int empId;

    @Column(name = "E_Name")
    private String empName;

    @ManyToMany
    @JoinTable(
        name = "Employee_Project",
        joinColumns = @JoinColumn(name = "emp_id"),
        inverseJoinColumns = @JoinColumn(name = "project_id")
)
    private List<Project> projects;
}
