package io.github.cursodsousa.mscartoes.domain;

import java.math.BigDecimal;

public class CartaoRequest {

    private String nome;
    private BandeiraCartao bandeira;
    private java.math.BigDecimal renda;
    private java.math.BigDecimal limite;

    public CartaoRequest() {
    }

    public CartaoRequest(String nome, BandeiraCartao bandeira, BigDecimal renda, BigDecimal limite) {
        this.nome = nome;
        this.bandeira = bandeira;
        this.renda = renda;
        this.limite = limite;
    }

    public Cartao toModel() {
        return new Cartao(null, nome, bandeira, renda, limite);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public BandeiraCartao getBandeira() {
        return bandeira;
    }

    public void setBandeira(BandeiraCartao bandeira) {
        this.bandeira = bandeira;
    }

    public java.math.BigDecimal getRenda() {
        return renda;
    }

    public void setRenda(java.math.BigDecimal renda) {
        this.renda = renda;
    }

    public java.math.BigDecimal getLimite() {
        return limite;
    }

    public void setLimite(java.math.BigDecimal limite) {
        this.limite = limite;
    }

}
