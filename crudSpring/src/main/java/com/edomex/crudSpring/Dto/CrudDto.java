package com.edomex.crudSpring.Dto;

import  java.util.Date;

public record CrudDto(
        int cve_crud,
        String desc_crud,
        String email_crud,
        String clave_sp_crud
) {
}
