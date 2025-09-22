package com.ironhack.clientes25bis.Services;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ironhack.clientes25bis.DTO.EmpleadoDTO;
import com.ironhack.clientes25bis.Entity.Empleado;
import com.ironhack.clientes25bis.Entity.Telefono;
import com.ironhack.clientes25bis.Repository.EmpleadoRepository;

@Service
public class EmpleadoServicio {
    
    @Autowired
    private EmpleadoRepository empleadoRepositorio;


     // obtener todos empleados DTO:
     // en servicio va la lógica, y así se deja limpio el controlador 
    public List<EmpleadoDTO> obtenerEmpleadosDTO() {
        List<Empleado> empleados = empleadoRepositorio.findAll();
        List<EmpleadoDTO> empleadosDTO = new ArrayList<>();

        for (Empleado empleado : empleados) {
            EmpleadoDTO dto = new EmpleadoDTO();

            dto.setNombreEmpleado(empleado.getNombreEmpleado());
            dto.setPuesto(empleado.getPuesto());
            dto.setImagenPerfil(empleado.getImagenPerfil());

            // Convertimos la lista de teléfonos a una lista de Strings
            List<String> numerosTelefono = new ArrayList<>();
            if (empleado.getTelefonos() != null) {
                // si hay resultado (si no es null), entonces:
                for (Telefono tel : empleado.getTelefonos()) {
                    numerosTelefono.add(tel.getNumero());
                }
            }
            dto.setTelefonos(numerosTelefono);

            empleadosDTO.add(dto);
        }
        return empleadosDTO;
    }

    // obtener uno si existe el id (por eso Optional)
    public Optional<EmpleadoDTO> obtenerEmpleadoDTOPorId(Long id) {
        Optional<Empleado> empleadoOpt = empleadoRepositorio.findById(id);

        if (empleadoOpt.isPresent()) {
            Empleado empleado = empleadoOpt.get();
            EmpleadoDTO dto = new EmpleadoDTO();

            dto.setNombreEmpleado(empleado.getNombreEmpleado());
            dto.setPuesto(empleado.getPuesto());
            dto.setImagenPerfil(empleado.getImagenPerfil());

            // Convertir teléfonos (a lista de strings)
            List<String> numeros = new ArrayList<>();
            if (empleado.getTelefonos() != null) {
                for (Telefono tel : empleado.getTelefonos()) {
                    numeros.add(tel.getNumero());
                }
            }
            dto.setTelefonos(numeros);

            return Optional.of(dto); //usa Optional.ofNullable(dto) si dto puede ser nulo (en caso que no separáramos la logica, pero en este no hace falta)
        } else {
            return Optional.empty(); //Postman muestra null
        }
    }


    //Listado de nombres y telefonos solamente
    public List<Object[]> obtenerNombreYTelefono(){
        return empleadoRepositorio.obtenerNombreYTelefono();
    }


    // guardar uno
    public Empleado registEmpleados(Empleado empleado){
        return empleadoRepositorio.save(empleado);
    }

    // borrar uno
    public void borrarEmpleado(Long id){
        empleadoRepositorio.deleteById(id);
    }

}
