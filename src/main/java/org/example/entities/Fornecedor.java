package org.example.entities;

import jakarta.persistence.*;

@Entity
public class Fornecedor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "razao_social", nullable = false, length = 150)
    private String razaoSocial;

    @Column(name = "nome_fantasia", nullable = false, length = 150)
    private String nomeFantasia;

    @Column(name = "cnpj", nullable = false, unique = true, length = 20)
    private String cnpj;

    @Column(name = "inscricao_estadual", length = 50)
    private String inscricaoEstadual;

    @Column(name = "nome_representante", length = 100)
    private String nomeRepresentante;

    @Column(name = "condicoes_pagamento", length = 100)
    private String condicoesPagamento;


    @Column(name = "prazo_medio_entrega", length = 50)
    private String prazoMedioEntrega;

    @Column(name = "status", length = 20)
    private String status;

    @Column(name = "observacoes", length = 100)
    private String observacoes;

    public Fornecedor() {
    }

    public Fornecedor(String razaoSocial, String nomeFantasia, String cnpj, String inscricaoEstadual,
                      String nomeRepresentante, String condicoesPagamento, String prazoMedioEntrega,
                      String status, String observacoes) {
        this.razaoSocial = razaoSocial;
        this.nomeFantasia = nomeFantasia;
        this.cnpj = cnpj;
        this.inscricaoEstadual = inscricaoEstadual;
        this.nomeRepresentante = nomeRepresentante;
        this.condicoesPagamento = condicoesPagamento;
        this.prazoMedioEntrega = prazoMedioEntrega;
        this.status = status;
        this.observacoes = observacoes;
    }

    public Long getId() {
        return id;
    }
    public String getRazaoSocial() {
        return razaoSocial;
    }
    public void setRazaoSocial(String razaoSocial) {
        this.razaoSocial = razaoSocial;
    }
    public String getNomeFantasia() {
        return nomeFantasia;
    }
    public void setNomeFantasia(String nomeFantasia) {
        this.nomeFantasia = nomeFantasia;
    }
    public String getCnpj() {
        return cnpj;
    }
    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }

    public String getInscricaoEstadual() {
        return inscricaoEstadual;
    }
    public void setInscricaoEstadual(String inscricaoEstadual) {
        this.inscricaoEstadual = inscricaoEstadual;
    }
    public String getNomeRepresentante() {
        return nomeRepresentante;
    }
    public void setNomeRepresentante(String nomeRepresentante) {
        this.nomeRepresentante = nomeRepresentante;
    }
    public String getCondicoesPagamento() {
        return condicoesPagamento;
    }
    public void setCondicoesPagamento(String condicoesPagamento) {
        this.condicoesPagamento = condicoesPagamento;
    }
    public String getPrazoMedioEntrega() {
        return prazoMedioEntrega;
    }
    public void setPrazoMedioEntrega(String prazoMedioEntrega) {
        this.prazoMedioEntrega = prazoMedioEntrega;
    }
    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }
    public String getObservacoes() {
        return observacoes;
    }
    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }

    public void setId(Long id) {
        this.id = id;
    }

}