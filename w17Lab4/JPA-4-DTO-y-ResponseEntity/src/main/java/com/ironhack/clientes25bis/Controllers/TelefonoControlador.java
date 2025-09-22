package com.ironhack.clientes25bis.Controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ironhack.clientes25bis.Entity.Telefono;
import com.ironhack.clientes25bis.Services.TelefonoServicio;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/telefonos")
@Tag(
    name = "Teléfonos",
    description = "Gestión de teléfonos asociados a los empleados. Permite realizar operaciones CRUD básicas."
)
public class TelefonoControlador {

    @Autowired
    private TelefonoServicio telefonoServicio;

    @GetMapping
     @Operation(
        summary = "Listar todos los teléfonos",
        description = "Devuelve un listado con todos los teléfonos registrados en la base de datos."
    )
    public List<Telefono> listarTelefonos() {
        return telefonoServicio.obtenerTodos();
    }

    @GetMapping("/{id}")
    @Operation(
        summary = "Obtener un teléfono por ID",
        description = """
            Recupera los datos de un teléfono específico a partir de su identificador único.
            - Si el teléfono existe, devuelve el objeto correspondiente.
            - Si no existe, devuelve un `Optional.empty()`.
            """
    )
    public Optional<Telefono> obtenerTelefono(@PathVariable Long id) {
        return telefonoServicio.obtenerPorId(id);
    }
    

    @PostMapping
     @Operation(
        summary = "Agregar un nuevo teléfono",
        description = "Permite registrar un nuevo teléfono en la base de datos a partir de un objeto JSON enviado en el cuerpo de la petición."
    )
    public Telefono agregarTelefono(@RequestBody Telefono telefono) {
        return telefonoServicio.guardarTelefono(telefono);
    }

    @DeleteMapping("/{id}")
    @Operation(
        summary = "Eliminar un teléfono",
        description = """
            Elimina un teléfono de la base de datos a partir de su identificador único.
            <li> Si la operación es exitosa, devuelve un **204 No Content**</li>.
            """
    )
    public ResponseEntity<Void> eliminarTelefono(@PathVariable Long id) {
        telefonoServicio.eliminarTelefono(id);
        return ResponseEntity.noContent().build();
    }
}

