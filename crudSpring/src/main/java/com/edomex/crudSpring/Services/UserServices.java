package com.edomex.crudSpring.Services;

import com.edomex.crudSpring.Dto.UserDto;
import com.edomex.crudSpring.Models.Users;
import org.apache.catalina.User;

import java.util.Optional;

public interface UserServices {

    // Función que se encargará de crear al usuario
    Users guardarUsuario(UserDto userDto);

    // Función que se encargará de realizar una búsqueda de usuario por clave
    Users busquedaUsuario(String clave_servidor_publico);

    // Función que se encargará de modificar un usuario
    Users actualizarUsuario(String claveServidorPublico);

    // Función que se encargará de eliminar un usuario
    boolean eliminarUsuario(String claveServidorPublico);
}
