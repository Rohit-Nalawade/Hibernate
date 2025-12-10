package org.example;

import org.example.entity.Address;
import org.example.entity.Student;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;

import java.util.ArrayList;
import java.util.List;
// One to Many example
public class Main {
public static void main(String[] args) {
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.
    System.out.printf("Hello and welcome!");

    StandardServiceRegistry registry= new StandardServiceRegistryBuilder()
            .configure("hibernate.cfg.xml").build();

    SessionFactory factory= new MetadataSources(registry).buildMetadata().buildSessionFactory();

    Session session= factory.openSession();

    Transaction transaction= session.beginTransaction();
    try {
        Student student= new Student();
        student.setStudentName("Prajakta");

        Address address1= new Address();
        address1.setCity("Pune");
        address1.setStudent(student);// bi-directional mapping
      //  address1.setStudent(student);--unidirectional mapping remove this

        Address address2= new Address();
        address2.setCity("Sangli");
        address2.setStudent(student);
      //  address2.setStudent(student);--unidirectional mapping remove this

        Address address3= new Address();
        address3.setCity("Mumbai");
        address3.setStudent(student);
      //  address3.setStudent(student);--unidirectional mapping remove this

        List<Address>list= new ArrayList<>();
        list.add(address1);
        list.add(address2);
        list.add(address3);

        student.setAddress(list);

        session.persist(student);

        transaction.commit();
        System.out.println("Data inserted successfully...");

        // get data
        Student studentData=session.get(Student.class, 1);
        System.out.println("Student Id : "+studentData.getStudentId());
        System.out.println("Student name : "+studentData.getStudentName());

        //Lazy loading - Jab .getAddress.size kiya tak query ne select  kiya
        // query runs 2 times

//        System.out.println("Student Address size : "+studentData.getAddress().size());

        // but we want address also at the time of student object creation
        // This is Eager loading
        //for that go to Student entity
        // Add fetch type=eager
        // query runs only 1 time
        System.out.println("Student Address size : "+studentData.getAddress().size());





        // Fetch Address and its student (uni directional)
        Address fetchedAddress1 = session.get(Address.class, 1);
        System.out.println("Address1: "
                + fetchedAddress1.getCity()
                + ", belongs to Student: ");
               // + fetchedAddress.getStudent().getStudentName()); -- for unidirectional mapping this is not possible


        // Fetch Address and its student (bidirectional)
        Address fetchedAddress2 = session.get(Address.class, 2);
        System.out.println("Address 2: "
                + fetchedAddress2.getCity()
                + ", belongs to Student: "
                + fetchedAddress2.getStudent().getStudentName());


    } catch (Exception e) {
        System.out.println("Error........");
        throw new RuntimeException(e);
    }finally {
        session.close();
    }










}
}