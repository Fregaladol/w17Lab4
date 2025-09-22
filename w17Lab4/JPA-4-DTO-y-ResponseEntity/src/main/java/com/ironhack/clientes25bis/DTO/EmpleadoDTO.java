package com.ironhack.clientes25bis.DTO;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

// DTO (Data Transfer Object): me filtra los campos que se devuelven de la entidad (protege los datos que no quiero que sean visibles)

// @Data es como poner @Setter y @Getter
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmpleadoDTO {
    private String nombreEmpleado;
    private String puesto;
    private String imagenPerfil;
    private List<String> telefonos;
} // hemos filtrado los campos de respuesta
