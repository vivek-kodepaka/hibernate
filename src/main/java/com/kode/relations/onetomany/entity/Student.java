package com.kode.relations.onetomany.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
//@ToString
public class Student {

    @Id
    private int sId;

    private String sName;

    @OneToMany(cascade = CascadeType.ALL,mappedBy = "student")
    @ToString.Exclude
    //@JoinColumn(name = "fk_sID")
    private List<Laptop> laptops=new ArrayList<>();

    public void addLaptop(Laptop laptop){
        if(laptops == null){
            laptops=new ArrayList<>();
        }
        laptop.setStudent(this);
        laptops.add(laptop);
    }

}
