package com.edomex.crudSpring.Controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.sql.DataSource;
import java.sql.Connection;

@RestController
public class PingController {

    private final DataSource dataSource;

    public PingController(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @GetMapping("/ping")
    public String ping() {
        try (Connection conn = dataSource.getConnection()) {
            return "✅ Conexión exitosa a la base de datos: " + conn.getMetaData().getURL();
        } catch (Exception e) {
            return "❌ Error al conectar a la base de datos: " + e.getMessage();
        }
    }
}
