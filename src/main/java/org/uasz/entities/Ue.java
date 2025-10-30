package org.uasz.entities;

import jakarta.persistence.*;
import org.uasz.enums.Departement;

import java.util.Collection;

@Entity
@Table(name = "ues")
public class Ue {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private  String code;
    private String libelle;
    private Departement departement;
    @OneToMany(mappedBy = "ue")
    private Collection<Ec> ecs;

    public Ue() {
    }

    public Ue(Long id, String code, String libelle, Departement departement) {
        this.id = id;
        this.code = code;
        this.libelle = libelle;
        this.departement = departement;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public Departement getDepartement() {
        return departement;
    }

    public void setDepartement(Departement departement) {
        this.departement = departement;
    }
}
