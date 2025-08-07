package com.edomex.crudSpring.Services;

import com.edomex.crudSpring.Dto.CrudDto;
import com.edomex.crudSpring.Models.Curd_Java;
import org.apache.catalina.User;

import java.util.Optional;


public interface CrudServices {
    Curd_Java guardarCrud(CrudDto crudDto);

    Curd_Java busquedaCrud(String clave_sp_crud);

    Curd_Java actualizarCrud(String clave_sp_crud);

    boolean eliminarCrud(String clave_sp_crud);
}
