package com.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "materiel")
public class Materiel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idMateriel;
    private String type;
    private String etat;

    @ManyToOne
    @JoinColumn(name = "id_site")
    private Site site;

    @ManyToOne
    @JoinColumn(name = "id_utilisateur")
    private Utilisateur utilisateur;

	public Integer getIdMateriel() {
		return idMateriel;
	}

	public void setIdMateriel(Integer idMateriel) {
		this.idMateriel = idMateriel;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getEtat() {
		return etat;
	}

	public void setEtat(String etat) {
		this.etat = etat;
	}

	public Site getSite() {
		return site;
	}

	public void setSite(Site site) {
		this.site = site;
	}

	public Utilisateur getUtilisateur() {
		return utilisateur;
	}

	public void setUtilisateur(Utilisateur utilisateur) {
		this.utilisateur = utilisateur;
	}
    
	@Override
	public boolean equals(Object o) {
	    if (this == o) return true;
	    if (!(o instanceof Materiel)) return false;
	    Materiel other = (Materiel) o;
	    return idMateriel != null && idMateriel.equals(other.idMateriel);
	}

	@Override
	public int hashCode() {
	    return java.util.Objects.hashCode(idMateriel);
	}
}