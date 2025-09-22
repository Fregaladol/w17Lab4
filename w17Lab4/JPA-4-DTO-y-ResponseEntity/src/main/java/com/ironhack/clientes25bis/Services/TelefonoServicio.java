package com.ironhack.clientes25bis.Services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ironhack.clientes25bis.Entity.Telefono;
import com.ironhack.clientes25bis.Repository.TelefonoRepository;

@Service
public class TelefonoServicio {

    @Autowired
    private TelefonoRepository telefonoRepositorio;


    public List<Telefono> obtenerTodos() {
        return telefonoRepositorio.findAll();
    }

    public Optional<Telefono> obtenerPorId(Long id) {
        return telefonoRepositorio.findById(id);
    }

    
    public Telefono guardarTelefono(Telefono telefono) {
        return telefonoRepositorio.save(telefono);
    }



    public void eliminarTelefono(Long id) {
        telefonoRepositorio.deleteById(id);
    }
}
