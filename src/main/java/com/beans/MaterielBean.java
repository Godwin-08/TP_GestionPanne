package com.beans;

import com.entities.Materiel;
import com.entities.Site;
import com.entities.Utilisateur;
import com.session.MaterielService;
import com.session.SiteService;
import com.session.UtilisateurService;
import jakarta.annotation.PostConstruct;
import jakarta.ejb.EJB;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.List;

@Named
@ViewScoped
public class MaterielBean implements Serializable {

    private static final long serialVersionUID = 1L;

    @EJB
    private MaterielService materielService;

    @EJB
    private SiteService siteService;

    @EJB
    private UtilisateurService utilisateurService;

    private Materiel materiel = new Materiel();
    private List<Materiel> materiels;
    private List<Site> sites;
    private List<Utilisateur> utilisateurs;

    @PostConstruct
    public void init() {
        materiels = materielService.findAll();
        sites = siteService.findAll();
        utilisateurs = utilisateurService.findAll();
    }

    public void save() {
        if (materiel.getIdMateriel() == null) {
            materielService.create(materiel);
        } else {
            materielService.update(materiel);
        }
        materiel = new Materiel();
        materiels = materielService.findAll();
    }

    public void edit(Materiel m) {
        materiel = m;
    }

    public void delete(Materiel m) {
        materielService.delete(m);
        materiels = materielService.findAll();
    }

    public void cancel() {
        materiel = new Materiel();
    }

    public Materiel getMateriel() { return materiel; }
    public void setMateriel(Materiel materiel) { this.materiel = materiel; }
    public List<Materiel> getMateriels() { return materiels; }
    public List<Site> getSites() { return sites; }
    public List<Utilisateur> getUtilisateurs() { return utilisateurs; }
}
