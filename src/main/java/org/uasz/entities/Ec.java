package org.uasz.entities;


import jakarta.persistence.*;
import org.uasz.enums.Departement;

@Entity
@Table(name = "ecs")
public class Ec {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private  String code;
    private String libelle;
    @ManyToOne
    private Ue ue;

    public Ec() {
    }

    public Ec(Long id, String code, String libelle, Ue ue) {
        this.id = id;
        this.code = code;
        this.libelle = libelle;
        this.ue = ue;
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

    public Ue getUe() {
        return ue;
    }

    public void setUe(Ue ue) {
        this.ue = ue;
    }
}
