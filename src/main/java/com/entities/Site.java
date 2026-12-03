package com.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "site")
public class Site {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idSite;
    private String nom;
    private String localisation;
	public Integer getIdSite() {
		return idSite;
	}
	public void setIdSite(Integer idSite) {
		this.idSite = idSite;
	}
	public String getNom() {
		return nom;
	}
	public void setNom(String nom) {
		this.nom = nom;
	}
	public String getLocalisation() {
		return localisation;
	}
	public void setLocalisation(String localisation) {
		this.localisation = localisation;
	}
    
	@Override
	public boolean equals(Object o) {
	    if (this == o) return true;
	    if (!(o instanceof Site)) return false;
	    Site other = (Site) o;
	    return idSite != null && idSite.equals(other.idSite);
	}

	@Override
	public int hashCode() {
	    return java.util.Objects.hashCode(idSite);
	}
}