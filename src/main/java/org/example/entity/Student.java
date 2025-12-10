package org.example.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.List;

@Entity
@Table(name = "EagerLazyStudent")
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int studentId;

   @JoinColumn(name = "Student_Name")
    private  String studentName;

//// Lazy loading
//@OneToMany(mappedBy = "student", cascade = CascadeType.ALL)


//unidirectional mappings
//@OneToMany( cascade = CascadeType.ALL)
//@JoinColumn(name = "student_id")

// bidirectional mapping
@OneToMany(mappedBy = "student", cascade = CascadeType.ALL,fetch = FetchType.EAGER)
   private List<Address> address;
}
