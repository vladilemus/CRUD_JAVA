/*
* FLUJO PRINCIPAL DE SPRING
(1) El Frontend manda un POST con JSON (array) →
(2) El Controlador lo recibe con @RequestBody →
(3) El Controlador usa el Servicio (opcional) →
(4) El Servicio llama al Repositorio (JPA) →
(5) El Repositorio ejecuta consultas en la BD →
(6) El resultado sube de nuevo al controlador →
(7) El Controlador responde al cliente (JSON)
* */
package com.edomex.crudSpring.Models;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data  //me encapsula los geter and sethers

@Entity
@Table(name = "usuarios")
public class Users {

///* ESTA COSA ES EL MODELO REPRESENTACION LIGICA DE LA TABLA

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long cve_usuario;

    private int cve_tipoUsuario;
    private String cve_adscricpcion;
    private String cve_sindicato;
    private String cve_estado;
    private String cve_municipio;
    private String cve_ciudadDom;
    private String cve_ciudadTra;
    private String cve_unidadejecutora;

    private String nom_usuario;
    private String ape_paterno;
    private String ame_materno;

    @Column(name = "clave_Servidor_Publico", unique = true)
    private String clave_servidor_publico;

    private String puestoFuncional;

    @Column(unique = true)
    private String email;

    @Column(unique = true)
    private String rfc;

    @Column(unique = true)
    private String curp;

    @Column(unique = true)
    private String issemyn;

    private String puesto;
    private String nyr;
    private String telefono;
    private String telefonoCT;

    private LocalDateTime fechaIngresoIss;
    private LocalDateTime fechaRegistro;
    private LocalDate fechaAntiguedad;
    private LocalDate fechaUltimoRol;

    private String actualizado;
    private String activo_jubilado;
    private String docente_administrativo;

    private int anios;
    private int meses;
    private int dias;

    private String pregunta;

    // Getters y Setters — puedes generarlos automáticamente con Lombok si gustas
}
