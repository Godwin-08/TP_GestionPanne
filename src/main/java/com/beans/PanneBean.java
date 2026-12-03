package com.beans;

import com.entities.Materiel;
import com.entities.Panne;
import com.entities.Priorite;
import com.entities.StatutPanne;
import com.entities.Technicien;
import com.session.MaterielService;
import com.session.PanneService;
import com.session.TechnicienService;
import jakarta.annotation.PostConstruct;
import jakarta.ejb.EJB;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.List;

@Named
@ViewScoped
public class PanneBean implements Serializable {

    @EJB
    private PanneService panneService;
    @EJB
    private MaterielService materielService;
    @EJB
    private TechnicienService technicienService;

    private Panne panne = new Panne();
    private List<Panne> pannes;
    private List<Panne> pannesEnCours;
    private List<Materiel> materiels;
    private List<Technicien> techniciens;
    private StatutPanne filtreStatut;   // null = toutes les pannes
    private long nombrePannesDeclarees;
    private long nombrePannesEnCours;
    private long nombrePannesResolues;
    private long nombrePannesCloturees;

    @PostConstruct
    public void init() {
        materiels = materielService.findAll();
        techniciens = technicienService.findAll();
        chargerPannes();
    }

    // Charge la liste en tenant compte du filtre
    public void chargerPannes() {
        if (filtreStatut == null) {
            pannes = panneService.findAll();
            actualiserStatistiques(pannes);
        } else {
            pannes = panneService.findByStatut(filtreStatut);
        }
        pannesEnCours = panneService.findEnCours();
    }

    private void actualiserStatistiques(List<Panne> toutesLesPannes) {
        nombrePannesDeclarees = 0;
        nombrePannesEnCours = 0;
        nombrePannesResolues = 0;
        nombrePannesCloturees = 0;

        for (Panne p : toutesLesPannes) {
            if (p.getStatut() == null) {
                continue;
            }
            switch (p.getStatut()) {
                case DECLAREE: nombrePannesDeclarees++; break;
                case EN_COURS: nombrePannesEnCours++; break;
                case RESOLUE: nombrePannesResolues++; break;
                case CLOTUREE: nombrePannesCloturees++; break;
            }
        }
    }

    // Nouvelle panne → declarer() (statut DECLAREE + date du jour)
    public void save() {
        if (panne.getIdPanne() == null) {
            panneService.declarer(panne);
        } else {
            panneService.update(panne);
        }
        panne = new Panne();
        chargerPannes();
    }

    public void edit(Panne p) {
        panne = p;
    }

    public void delete(Panne p) {
        panneService.delete(p);
        chargerPannes();
    }

    public void cancel() {
        panne = new Panne();
    }

    // Workflow : passe au statut suivant
    public void avancer(Panne p) {
        panneService.avancerStatut(p.getIdPanne());
        chargerPannes();
    }

    // Texte du bouton selon le statut actuel
    public String libelleAction(StatutPanne s) {
        switch (s) {
            case DECLAREE: return "Démarrer";
            case EN_COURS: return "Résoudre";
            case RESOLUE:  return "Clôturer";
            default:       return "";
        }
    }

    // Valeurs des enums pour les listes déroulantes
    public Priorite[] getPriorites() { return Priorite.values(); }
    public StatutPanne[] getStatuts() { return StatutPanne.values(); }

    public Panne getPanne() { return panne; }
    public void setPanne(Panne panne) { this.panne = panne; }
    public List<Panne> getPannes() { return pannes; }
    public List<Panne> getPannesEnCours() { return pannesEnCours; }
    public long getNombrePannesDeclarees() { return nombrePannesDeclarees; }
    public long getNombrePannesEnCours() { return nombrePannesEnCours; }
    public long getNombrePannesResolues() { return nombrePannesResolues; }
    public long getNombrePannesCloturees() { return nombrePannesCloturees; }
    public List<Materiel> getMateriels() { return materiels; }
    public List<Technicien> getTechniciens() { return techniciens; }
    public StatutPanne getFiltreStatut() { return filtreStatut; }
    public void setFiltreStatut(StatutPanne filtreStatut) { this.filtreStatut = filtreStatut; }
}