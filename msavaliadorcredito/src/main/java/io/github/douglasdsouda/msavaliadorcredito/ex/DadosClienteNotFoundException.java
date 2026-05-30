package io.github.douglasdsouda.msavaliadorcredito.ex;

public class DadosClienteNotFoundException extends RuntimeException {

    public DadosClienteNotFoundException() {
        super("Dados do cliente não encontrados para o CPF informado.");
    }

}
