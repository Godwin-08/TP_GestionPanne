package com.entities;

import java.util.Date;
import jakarta.persistence.*;

@Entity
@Table(name = "panne")
public class Panne {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idPanne;

    @Column(length = 500)
    private String description;

    @Temporal(TemporalType.DATE)
    private Date datePanne;

    @Enumerated(EnumType.STRING)
    private StatutPanne statut = StatutPanne.DECLAREE;

    @Enumerated(EnumType.STRING)
    private Priorite priorite;

    @ManyToOne
    @JoinColumn(name = "id_materiel")
    private Materiel materiel;

    @ManyToOne
    @JoinColumn(name = "id_technicien")
    private Technicien technicien;

	public Integer getIdPanne() {
		return idPanne;
	}

	public void setIdPanne(Integer idPanne) {
		this.idPanne = idPanne;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Date getDatePanne() {
		return datePanne;
	}

	public void setDatePanne(Date datePanne) {
		this.datePanne = datePanne;
	}

	public StatutPanne getStatut() {
		return statut;
	}

	public void setStatut(StatutPanne statut) {
		this.statut = statut;
	}

	public Priorite getPriorite() {
		return priorite;
	}

	public void setPriorite(Priorite priorite) {
		this.priorite = priorite;
	}

	public Materiel getMateriel() {
		return materiel;
	}

	public void setMateriel(Materiel materiel) {
		this.materiel = materiel;
	}

	public Technicien getTechnicien() {
		return technicien;
	}

	public void setTechnicien(Technicien technicien) {
		this.technicien = technicien;
	}
    
    
}