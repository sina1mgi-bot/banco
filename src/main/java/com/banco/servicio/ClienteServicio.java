package com.banco.servicio;

import com.banco.exception.CaracterFaltante;
import com.banco.model.Cliente;
import com.banco.repositorio.ClienteRepositorio;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
//spring maneja todos los objetos lanzando beans
//dependencia circular, es que una clase depende de si misma (service --> repository --> service)
public class ClienteServicio {

    private final ClienteRepositorio clienteRepositorio;


    public ClienteServicio(ClienteRepositorio clienteRepositorio) {
        this.clienteRepositorio = clienteRepositorio;
    }

    public List<Cliente> getClientes(){
        return clienteRepositorio.getClientes();
    }

    public Cliente guardarCliente(Cliente cliente){

        boolean validEmail = cliente.getEmail().contains("@");
        if (!validEmail){
            //log.warn("Email no válido: "+cliente.getEmail());
            throw new CaracterFaltante("El email debe de contener @");
        }

        return clienteRepositorio.guardarCliente(cliente);
    }











}
