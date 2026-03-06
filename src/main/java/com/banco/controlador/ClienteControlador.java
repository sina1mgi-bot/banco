package com.banco.controlador;
import com.banco.model.Cliente;
import com.banco.servicio.ClienteServicio;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clientes")
@Slf4j //Loggear mensajes en la consola, mostrarlos
public class ClienteControlador {

    private final ClienteServicio clienteServicio;


    public ClienteControlador(ClienteServicio clienteServicio) {
        this.clienteServicio = clienteServicio;
    }

    /*
    @GetMapping
    public ResponseEntity<List<Cliente>> getClientes(){
        List<Cliente> clientes = clienteServicio.getClientes();
        return new ResponseEntity<>(clientes, HttpStatus.OK);
    }
     */

    @GetMapping

    public ResponseEntity<List<Cliente>> getClientes(){
        return ResponseEntity.ok(clienteServicio.getClientes());
    }

    @PostMapping
    public ResponseEntity<Cliente> guardarCliente(@RequestBody Cliente cliente){
        log.info("Guardando cliente con nombre: "+cliente.getNombre());
        return new ResponseEntity<>(clienteServicio.guardarCliente(cliente), HttpStatus.CREATED);
    }






}
