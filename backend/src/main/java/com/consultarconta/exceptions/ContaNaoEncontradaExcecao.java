package com.consultarconta.exceptions;

public class ContaNaoEncontradaExcecao extends RuntimeException {
    
    public ContaNaoEncontradaExcecao(String mensagem) {
        super(mensagem);
    }
    
    public ContaNaoEncontradaExcecao(String mensagem, Throwable causa) {
        super(mensagem, causa);
    }
}
