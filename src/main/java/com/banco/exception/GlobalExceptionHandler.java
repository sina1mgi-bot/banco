package com.banco.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice //intercepte las excepciones
public class GlobalExceptionHandler { //definir que la exception lance un 400

    @ExceptionHandler(CaracterFaltante.class) //define cual exception se maneja
    public ResponseEntity<String> handleCaracterFaltante(CaracterFaltante caracterFaltante){ //parametros
        return new ResponseEntity<>(caracterFaltante.getMessage(), HttpStatus.BAD_REQUEST); //estatus
    }



}
