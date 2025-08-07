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

package com.edomex.crudSpring.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

/// jalamos el modelo de nuestra tabla
import com.edomex.crudSpring.Models.Users;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface UserRepository extends JpaRepository<Users, Long> {

    @Query(value = " SELECT * FROM usuarios WHERE email = :email  OR rfc =  OR curp = ' ' OR issemyn = ' ' OR claveServidorPublico = ' ' ", nativeQuery = true)
    public Users validacionUniques (String email,
                                    String rfc,
                                    String curp,
                                    String issemyn,
                                    String claveServidorPublico
                                    );

    @Query(value = "SELECT * FROM usuarios WHERE \"clave_servidor_publico\" = :clave_servidor_publico", nativeQuery = true)
    Users buscarUsuariosPorClaveServidorPublico(@Param("clave_servidor_publico") String clave_servidor_publico);

}
