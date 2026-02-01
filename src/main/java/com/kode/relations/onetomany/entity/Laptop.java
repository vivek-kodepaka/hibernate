package com.kode.relations.onetomany.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.*;

@Entity
@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
//@ToString
public class Laptop {
    @Id
    private int lId;
    private String lName;

    @ManyToOne
    @JoinColumn(name = "fk_student_sid")
    private Student student;


}
