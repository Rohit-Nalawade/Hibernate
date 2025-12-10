package org.servlet;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.servlet.entity.Employee;
import org.servlet.entity.Project;

import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
public static void main(String[] args) {
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.
    StandardServiceRegistry  registry= new StandardServiceRegistryBuilder()
            .configure("hibernate.cfg.xml").build();

    SessionFactory factory = new MetadataSources(registry)
            .buildMetadata()
            .buildSessionFactory();

    Session session= factory.openSession();

    Transaction transaction= session.beginTransaction();


    Employee employee1= new Employee();
    Employee employee2= new Employee();
    Employee employee3= new Employee();

    employee1.setEmpName("Rohit");
    employee2.setEmpName("Prajakta");
    employee3.setEmpName("Vaishnavi");

    Project project1= new Project();
    Project project2= new Project();
    Project project3= new Project();

    project1.setPName("Java");
    project2.setPName("C");
    project3.setPName("Spring boot");


    List<Employee>employeeList= new ArrayList<>();
    List<Project>projectList= new ArrayList<>();

    employeeList.add(employee1);
    employeeList.add(employee2);
    employeeList.add(employee3);

    projectList.add(project1);
    projectList.add(project2);
    projectList.add(project3);

    // --- Many-to-Many linking ---
    // Give all projects to employee1
    employee1.setProjects(projectList);

    project1.setEmployees(new ArrayList<>(List.of(employee1)));
    project2.setEmployees(new ArrayList<>(List.of(employee1)));
    project3.setEmployees(new ArrayList<>(List.of(employee1)));


// project2 → contains all employees

    project2.setEmployees(employeeList);

    // update reverse mapping:
    // add p2 to all employees’ project lists
    for (Employee e : employeeList) {
        if (e.getProjects() == null) {
            e.setProjects(new ArrayList<>());
        }
        if (!e.getProjects().contains(project2)) {
            e.getProjects().add(project2);
        }
    }

    // save employee
    session.persist(employee1);
    session.persist(employee2);
    session.persist(employee3);

    // save projects
    session.persist(project1);
    session.persist(project2);
    session.persist(project3);

    transaction.commit();
    session.close();
}
}