
package com.edomex.crudSpring.Controllers;


import com.edomex.crudSpring.Services.UserServices;
import com.edomex.crudSpring.Models.Users;
import com.edomex.crudSpring.Dto.UserDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/crudUsuarios")

public class UsersControllers {

    //inyectamo el service
    @Autowired
    private UserServices userServices;

    //creamos el usuario
    @PostMapping("/creacion/Usuarios")
    public ResponseEntity<Users> createUser(@RequestBody UserDto userDto) {
        Users nuevoUsuario = userServices.guardarUsuario(userDto);
        return ResponseEntity.ok(nuevoUsuario);
    }

    @GetMapping("/usuario/{claveServidorPublico}")
    public ResponseEntity<Users> buscarUsuario(@PathVariable String claveServidorPublico) {
        Users usuario = userServices.busquedaUsuario(claveServidorPublico);

        if (usuario != null) {
            return ResponseEntity.ok(usuario);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // modificamos el usuario
    @PutMapping("/update/Usuario/{clave_servidor_publico}")
    public ResponseEntity<Users> updateUser(@PathVariable String clave_servidor_publico) {
        Users usuarioActualizado = userServices.actualizarUsuario(clave_servidor_publico);

        if (usuarioActualizado != null) {
            return ResponseEntity.ok(usuarioActualizado);
        } else {
            return ResponseEntity.notFound().build();
        }
    }


    //borramos al usuario
    @DeleteMapping("/delete/Usuario/{claveServidorPublico}")
    public ResponseEntity<Void> deleteUser(@PathVariable String claveServidorPublico) {
        boolean eliminado = userServices.eliminarUsuario(claveServidorPublico);

        if (eliminado) {
            return ResponseEntity.noContent().build(); // 204 No Content
        } else {
            return ResponseEntity.notFound().build(); // 404 Not Found
        }
    }
}
