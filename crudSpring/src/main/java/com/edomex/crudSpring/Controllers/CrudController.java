package com.edomex.crudSpring.Controllers;

import com.edomex.crudSpring.Services.CrudServices;
import com.edomex.crudSpring.Models.Curd_Java;
import com.edomex.crudSpring.Dto.CrudDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/crudJava")
public class CrudController {

    @Autowired
    private CrudServices crudServices;

    //creamos el reguistro
    @PostMapping("/creacion/crudjava")
    public ResponseEntity<Curd_Java> crear(@RequestBody CrudDto crudDto) {
        Curd_Java creacionCrud = crudServices.guardarCrud(crudDto);
        return ResponseEntity.ok(creacionCrud);
    }

    //buscamos el registro
    @GetMapping("/busqueda/{clave_sp_crud}")
    public ResponseEntity<Curd_Java> busqueda(@PathVariable String clave_sp_crud) {
        Curd_Java busquedaCrud = crudServices.busquedaCrud(clave_sp_crud);

        if (busquedaCrud != null) {
            return ResponseEntity.ok(busquedaCrud);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    //modificamos el refistro
    @PutMapping("modificamos/crud/{clave_sp_crud}")
    public ResponseEntity<Curd_Java> updateCrud(@PathVariable String clave_sp_crud) {
        Curd_Java modificacionCrud = crudServices.actualizarCrud(clave_sp_crud);
        return ResponseEntity.ok(modificacionCrud); // Falta esto
    }

    //eliminamos el registro
    @DeleteMapping("/delete/Crud/{clave_sp_crud}")
    public ResponseEntity<CrudDto> deleteCrud(@PathVariable String clave_sp_crud) {
        boolean eliminado = crudServices.eliminarCrud(clave_sp_crud);
        if (eliminado) {
            return ResponseEntity.noContent().build(); // 204 No Content
        } else {
            return ResponseEntity.notFound().build(); // 404 Not Found
        }
    }
}
