package org.example.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "EagerLazyAddress")
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Address {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
    private int addressId;

    private String city;

    // undirectional mapping -remove below referances
//@ManyToOne
// //   @JoinColumn(name = "student_id")
//    private  Student student;


// Bidirectional mapping
@ManyToOne
    @JoinColumn(name = "student_id")
    private  Student student;

}
