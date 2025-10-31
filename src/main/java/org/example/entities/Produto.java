package org.example.entities;

import jakarta.persistence.*;

@Entity
public class Produto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "unidade", nullable = false, length = 50)
    private String unidade;

    @Column(name = "ferramenta", nullable = false, length = 100)
    private String ferramenta;

    @Column(name = "metros", nullable = false, length = 100)
    private String metros;

    @Column(name = "centimetros", nullable = false, length = 100)
    private String centimetros;

    @Column(name = "litro", nullable = false, length = 100)
    private String litro;

    @Column(name = "quilograma", nullable = false, length = 100)
    private String quilograma;

    @Column(name = "grama", nullable = false, length = 100)
    private String grama;

    @Column(name = "pacote", nullable = false, length = 100)
    private String pacote;

    @Column(name = "rolo", nullable = false, length = 100)
    private String rolo;

    public Produto() {
    }

    public Produto(String unidade, String ferramenta, String metros, String centimetros,
                   String litro, String quilograma, String grama, String pacote, String rolo) {
        this.unidade = unidade;
        this.ferramenta = ferramenta;
        this.metros = metros;
        this.centimetros = centimetros;
        this.litro = litro;
        this.quilograma = quilograma;
        this.grama = grama;
        this.pacote = pacote;
        this.rolo = rolo;
    }

    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }

    public String getUnidade() {
        return unidade;
    }

    public void setUnidade(String unidade) {
        this.unidade = unidade;
    }

    public String getFerramenta() {
        return ferramenta;
    }

    public void setFerramenta(String ferramenta) {
        this.ferramenta = ferramenta;
    }

    public String getMetros() {
        return metros;
    }

    public void setMetros(String metros) {
        this.metros = metros;
    }

    public String getCentimetros() {
        return centimetros;
    }

    public void setCentimetros(String centimetros) {
        this.centimetros = centimetros;
    }

    public String getLitro() {
        return litro;
    }

    public void setLitro(String litro) {
        this.litro = litro;
    }

    public String getQuilograma() {
        return quilograma;
    }

    public void setQuilograma(String quilograma) {
        this.quilograma = quilograma;
    }

    public String getGrama() {
        return grama;
    }

    public void setGrama(String grama) {
        this.grama = grama;
    }

    public String getPacote() {
        return pacote;
    }

    public void setPacote(String pacote) {
        this.pacote = pacote;
    }


    public String getRolo() {
        return rolo;
    }

    public void setRolo(String rolo) {
        this.rolo = rolo;
    }
}