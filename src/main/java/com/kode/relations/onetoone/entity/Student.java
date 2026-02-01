package com.kode.relations.onetoone.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Student {

    @Id
    private int sId;

    private String sName;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "laptop_l_id")
    private Laptop laptop;
}
