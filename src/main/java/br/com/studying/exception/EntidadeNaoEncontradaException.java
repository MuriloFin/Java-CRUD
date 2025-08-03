package br.com.studying.exception;

public class EntidadeNaoEncontradaException extends Exception{

    public EntidadeNaoEncontradaException(){
    }

    public EntidadeNaoEncontradaException(String message){
        super(message);
    }
}
