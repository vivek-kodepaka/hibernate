package com.kode.entity;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Entity
@Data
@Builder
public class Alien {
    @Id
    private int id;
    private String name;
    private String tech;
    @ElementCollection         // single @Embeded
    private List<Laptop> laptop;
}
