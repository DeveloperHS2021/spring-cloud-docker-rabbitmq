package io.github.douglasdsouda.msavaliadorcredito.model;

public class CartaoCliente {

    private String nome;
    private String bandeira;
    private Double limiteLiberado;

    public CartaoCliente() {
    }

    public CartaoCliente(String nome, String bandeira, Double limiteLiberado) {
        this.nome = nome;
        this.bandeira = bandeira;
        this.limiteLiberado = limiteLiberado;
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

    public Double getLimiteLiberado() {
        return limiteLiberado;
    }

    public void setLimiteLiberado(Double limiteLiberado) {
        this.limiteLiberado = limiteLiberado;
    }

}
