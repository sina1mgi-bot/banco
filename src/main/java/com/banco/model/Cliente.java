package com.banco.model;

import lombok.AllArgsConstructor;
import lombok.Data;

//Record: no se le puede settear atributos, no se le pueden poner, es solo para poner la información
//es una clase que ya tiene los getters


@Data //getter, setter
@AllArgsConstructor //constructor con todos los argumentos
public class Cliente{
    private Long id;
    private String nombre;
    private String apellido;
    private String email;
}



