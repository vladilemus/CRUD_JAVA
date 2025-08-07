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
package com.edomex.crudSpring;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CrudSpringApplication {

	public static void main(String[] args) {
		SpringApplication.run(CrudSpringApplication.class, args);
	}

}
