package com.cakes.domain;

import java.io.Serializable;

import jakarta.persistence.*;

@Entity
@Table(name = "SABOR")
public class Sabor implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @Column(name = "id_sabor")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idSabor;

    @Column(name = "nome_sabor")
    private String nomeSabor;

    public Sabor() {
        super();
    }

    public Sabor(Long idSabor, String nomeSabor) {
        this.idSabor = idSabor;
        this.nomeSabor = nomeSabor;
    }

    public Long getIdSabor() {
        return idSabor;
    }

    public void setIdSabor(Long idSabor) {
        this.idSabor = idSabor;
    }

    public String getNomeSabor() {
        return nomeSabor;
    }

    public void setNomeSabor(String nomeSabor) {
        this.nomeSabor = nomeSabor;
    }
}
