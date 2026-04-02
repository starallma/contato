package com.exemplo.contato.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class ContatoNaoEncontradoException
        extends RuntimeException {

    public ContatoNaoEncontradoException(Long id) {
        super("Contato com ID " + id + " não encontrado");
    }
}