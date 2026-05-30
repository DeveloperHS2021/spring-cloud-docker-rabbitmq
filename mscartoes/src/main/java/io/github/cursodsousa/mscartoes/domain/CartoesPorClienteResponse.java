package io.github.cursodsousa.mscartoes.domain;

import java.math.BigDecimal;

public class CartoesPorClienteResponse {

    private String nome;
    private String bandeira;
    private BigDecimal limiteLiberado;

    public static CartoesPorClienteResponse of(ClienteCartao clienteCartao) {
        return new CartoesPorClienteResponse(clienteCartao.getCartao().getNome(),
                clienteCartao.getCartao().getBandeira().toString(),
                clienteCartao.getLimite());
    }

    public CartoesPorClienteResponse() {
    }

    public CartoesPorClienteResponse(String nome, String bandeira, java.math.BigDecimal limite) {
        this.nome = nome;
        this.bandeira = bandeira;
        this.limiteLiberado = limite;
    }

    public static CartoesPorClienteResponse fromModel(ClienteCartao clienteCartao) {
        return new CartoesPorClienteResponse(
                clienteCartao.getCartao().getNome(),
                clienteCartao.getCartao().getBandeira().toString(),
                clienteCartao.getLimite());
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getBandeira() {
        return bandeira;
    }

    public void setBandeira(String bandeira) {
        this.bandeira = bandeira;
    }

    public BigDecimal getLimite() {
        return limiteLiberado;
    }

    public void setLimite(BigDecimal limite) {
        this.limiteLiberado = limite;
    }

}
