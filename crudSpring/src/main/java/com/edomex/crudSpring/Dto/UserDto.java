package com.edomex.crudSpring.Dto;

import java.util.Date;

public record UserDto(
        int cve_tipoUsuario,
        int cve_adscricpcion,
        int cve_sindicato,
        int cve_zonaEscolar,
        int cve_estado,
        int cve_municipio,
        int cve_ciudadDom,
        int cve_ciudadTra,
        int cve_unidadejecutora,
        String nom_usuario,
        String ape_paterno,
        String ame_materno,
        String clave_servidor_publico,
        String puestoFuncional,
        String email,
        String rfc,
        String curp,
        String issemyn,
        String puesto,
        String nyr,
        String telefono,
        String telefonoCT,
        Date fechaIngresoIss,
        Date fechaRegistro,
        Date fechaAntiguedad,
        Date fechaUltimoRol,
        String actualizado,
        String activo_jubilado,
        String docente_administrativo,
        int anios,
        int meses,
        int dias,
        String pregunta

) {
}
