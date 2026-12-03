package com.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "technicien")
public class Technicien {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idTechnicien;
    private String nom;
    private String specialite;
	public Integer getIdTechnicien() {
		return idTechnicien;
	}
	public void setIdTechnicien(Integer idTechnicien) {
		this.idTechnicien = idTechnicien;
	}
	public String getNom() {
		return nom;
	}
	public void setNom(String nom) {
		this.nom = nom;
	}
	public String getSpecialite() {
		return specialite;
	}
	public void setSpecialite(String specialite) {
		this.specialite = specialite;
	}
    
	@Override
	public boolean equals(Object o) {
	    if (this == o) return true;
	    if (!(o instanceof Technicien)) return false;
	    Technicien other = (Technicien) o;
	    return idTechnicien != null && idTechnicien.equals(other.idTechnicien);
	}

	@Override
	public int hashCode() {
	    return java.util.Objects.hashCode(idTechnicien);
	}
}