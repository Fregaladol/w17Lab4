package com.ironhack.clientes25bis.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.ironhack.clientes25bis.Entity.Empleado;

// extender los metodos del JPA repositorio pasandole el objeto y el tipo de la clave primaria (id)
public interface EmpleadoRepository extends JpaRepository<Empleado, Long>{
    // query directa sobre dos tablas como metodo extra en repositorio
    @Query(value = """
        SELECT e.nombre AS nombre, t.numero AS numero 
    FROM empleado e 
    JOIN telefono t ON e.id = t.empleado_id
    """, 
    nativeQuery = true)
    List<Object[]> obtenerNombreYTelefono();

    // si fuera uno solo, en vez Object seria String, o Integer, o lo que sea

    // existe algo parecido pero más potente llamado JPQL 
    // que usa los nombres de las clase y no de las columnas
    //trabaja más a nivel de java, y no existe el SELECT * => seria SELECT miobjeto
    /* 
    @Query("SELECT e.nombreEmpleado, t.numero FROM Empleado e JOIN e.telefonos t")
    List<Object[]> obtenerNombreYTelefono();
    */
}
