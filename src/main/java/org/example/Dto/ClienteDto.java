package org.example.Dto;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

public class ClienteDto {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "nome")
    private Long nome;

    @Column(name = "Cpf", nullable = false, length = 100)
    private String cpf;

    @Column(name = "rua", nullable = false, length = 100)
    private String rua;

    @Column(name = "cep", nullable = false, length = 100)
    private String cep;

    @Column(name = "numero", nullable = false, length = 100)
    private String numero;
    @Column(name = "telefone", nullable = false, length = 100)
    private String telefone;

    public Long getId() {
        return nome;
    }

    public void setId(Long nome) {
        this.nome = nome;
    }
    public String getCpf() {
        return cpf =cpf;
    }

    public void setcpf(Long cpf1){
        this.cpf = cpf;
    }
    public String getrua() {
        return rua =rua;
    }

    public void setrua(Long rua1){
        this.rua = rua;
    }
    public String getcep() {
        return cep =cep;
    }

    public void setcep(Long cep1){
        this.cep = cep;
    }
    public String getnumero (){
        return  numero = numero;
    }
    public void  settelefone(Long telefone){
        this.numero = numero;
    }

    public String gettelefone() {
        return telefone;
    }



    public void settelefone(String telefone) {
        this.telefone = telefone;
    }
    public ClienteDto (){

    }
}