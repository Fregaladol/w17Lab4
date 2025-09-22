package com.ironhack.clientes25bis.Controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ironhack.clientes25bis.DTO.EmpleadoDTO;
import com.ironhack.clientes25bis.Entity.Empleado;
import com.ironhack.clientes25bis.Services.EmpleadoServicio;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.web.bind.annotation.RequestMethod;

@CrossOrigin(origins = "*",
methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.PUT, RequestMethod.DELETE})

@RestController
@RequestMapping("/empleados")
@Tag(name="Empleados",description="Implementación de operaciones CRUD sobre la base de datos empleados25.")
public class EmpleadoControlador {

    @Autowired
    private EmpleadoServicio servicioEmpleado;

    @GetMapping
    @Operation(summary = "Obtiene una lista con todos los empleados", description = "<p>\n" + //
                "El método devuelve los datos de un empleado a partir de su ID. \n" + //
                "En caso de que no se encuentre, no detiene la ejecución gracias al uso de <code>Optional&lt;&gt;</code>, \n" + //
                "que permite manejar valores nulos. \n" + //
                "En ese escenario, se retorna una <code>ResponseEntity</code> con estado <em>Not Found</em>.\n" + //
                "</p>\n" + //
                "")
    public ResponseEntity<List<EmpleadoDTO>> listarEmpleadosDTO() {
        List<EmpleadoDTO> empleados = servicioEmpleado.obtenerEmpleadosDTO();
        return ResponseEntity.ok(empleados);
    }

    
    @GetMapping("/{id}")
    @Operation(
        summary = "Consultar un empleado por ID",
        description = """
            Recupera los datos de un empleado a partir de su identificador único.
            <li> Si el empleado existe, devuelve un **200 OK** con su información.</li>
            <li> Si no existe, devuelve un **404 Not Found**.</li>
            El uso de <code>Optional&lt;&gt;</code> permite manejar el caso de ausencia sin interrumpir la ejecución.
            """
    )
    public ResponseEntity<EmpleadoDTO> consultarUnEmpleado(@PathVariable Long id) {
        Optional<EmpleadoDTO> empleadoDTO = servicioEmpleado.obtenerEmpleadoDTOPorId(id);

        if (empleadoDTO.isPresent()) {
            return ResponseEntity.ok(empleadoDTO.get()); // 200 OK
        } else {
            return ResponseEntity.notFound().build(); // 404 not found
        }
    }

    @GetMapping("/nombre-telefono")
    @Operation(
        summary = "Obtener nombre y teléfonos de empleados",
        description = "Devuelve una lista con los nombres de los empleados y sus teléfonos asociados."
    )
    public List<Object[]> obtenerNombreYTelefonos(){
        return servicioEmpleado.obtenerNombreYTelefono();
    }

    @PostMapping
     @Operation(
        summary = "Registrar un nuevo empleado",
        description = "Permite registrar un nuevo empleado en la base de datos a partir de un objeto JSON enviado en el cuerpo de la petición."
    )
    public Empleado registrarEmpleado(@RequestBody Empleado empleadoJSON){
        return servicioEmpleado.registEmpleados(empleadoJSON);
    }

    @DeleteMapping("/{id}")
    @Operation(
        summary = "Eliminar un empleado",
        description = """
            Elimina un empleado de la base de datos a partir de su identificador único.
            <li> Si la operación es exitosa, devuelve un **204 No Content**. >/li>
            """
    )
    public ResponseEntity<Void> eliminarEmpleado(@PathVariable Long id){
        servicioEmpleado.borrarEmpleado(id);
        return ResponseEntity.noContent().build(); 
    }


}
