package org.servlet.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "ManyToManyProject")
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Project {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "P_Id")
    private int pId;

    @Column(name = "P_Name")
    private String pName;


    @ManyToMany(mappedBy = "projects")
    private List<Employee>employees;

}
