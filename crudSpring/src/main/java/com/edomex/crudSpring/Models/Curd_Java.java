package com.edomex.crudSpring.Models;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data

@Entity
@Table(name = "crud_java")

public class Curd_Java {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long cve_crud;

    private String desc_crud;

    @Column(unique = true)
    private String email_crud;

    private LocalDate fecha_crud;

    @Column(unique = true)
    private String clave_sp_crud;
}
