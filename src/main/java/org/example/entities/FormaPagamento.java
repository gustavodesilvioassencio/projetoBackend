package org.example.entities;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "forma_pagamento")
public class FormaPagamento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Long id;

    @NotBlank
    @Column(name = "nome", nullable = false, length = 100)
    private String nome;

    @NotBlank
    @Column(name = "codigo", nullable = false, length = 50, unique = true)
    private String codigo;

    @NotBlank
    @Column(name = "tipo", nullable = false, length = 50)
    private String tipo;

    @NotBlank
    @Column(name = "categoria", nullable = false, length = 50)
    private String categoria;

    public FormaPagamento() {
    }

    public FormaPagamento(String nome, String codigo, String tipo, String categoria) {
        this.nome = nome;
        this.codigo = codigo;
        this.tipo = tipo;
        this.categoria = categoria;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public void atualizarDados(FormaPagamento origem) {
        this.nome = origem.getNome();
        this.codigo = origem.getCodigo();
        this.tipo = origem.getTipo();
        this.categoria = origem.getCategoria();
    }
}
