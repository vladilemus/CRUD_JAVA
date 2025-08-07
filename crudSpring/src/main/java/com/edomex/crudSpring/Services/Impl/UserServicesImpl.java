package com.edomex.crudSpring.Services.Impl;

import com.edomex.crudSpring.Dto.UserDto;
import com.edomex.crudSpring.Models.Users;
import com.edomex.crudSpring.Repository.UserRepository;
import com.edomex.crudSpring.Services.UserServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServicesImpl implements UserServices {

    @Autowired
    private UserRepository userRepository;


    @Override
    public Users guardarUsuario(UserDto userDto) {
        Users user = new Users();
        user.setCve_tipoUsuario(userDto.cve_tipoUsuario());

        Users user2 = new Users();
        user2 =  userRepository.validacionUniques(userDto.email(), userDto.rfc(), userDto.curp(), userDto.issemyn(), userDto.clave_servidor_publico());

        if(user2 == null){
            //no hay coinicdencias
            return userRepository.save(user);
        } else {
            //si hay conicdencias
            return null;
        }

    }

    @Override
    public Users busquedaUsuario(String clave_servidor_publico) {
        return userRepository.buscarUsuariosPorClaveServidorPublico(clave_servidor_publico);
    }

    @Override
    public Users actualizarUsuario(String claveServidorPublico) {
        return null;
    }

    @Override
    public boolean eliminarUsuario(String claveServidorPublico) {
        return false;
    }
}
