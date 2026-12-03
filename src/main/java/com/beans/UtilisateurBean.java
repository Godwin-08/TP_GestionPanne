package com.beans;

import com.entities.Site;
import com.entities.Utilisateur;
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
public class UtilisateurBean implements Serializable {

    @EJB
    private UtilisateurService utilisateurService;

    @EJB
    private SiteService siteService;

    private Utilisateur utilisateur = new Utilisateur();
    private List<Utilisateur> utilisateurs;
    private List<Site> sites;   // pour la liste déroulante

    @PostConstruct
    public void init() {
        utilisateurs = utilisateurService.findAll();
        sites = siteService.findAll();
    }

    public void save() {
        if (utilisateur.getIdUtilisateur() == null) {
            utilisateurService.create(utilisateur);
        } else {
            utilisateurService.update(utilisateur);
        }
        utilisateur = new Utilisateur();
        utilisateurs = utilisateurService.findAll();
    }

    public void edit(Utilisateur u) {
        utilisateur = u;
    }

    public void delete(Utilisateur u) {
        utilisateurService.delete(u);
        utilisateurs = utilisateurService.findAll();
    }

    public void cancel() {
        utilisateur = new Utilisateur();
    }

    public Utilisateur getUtilisateur() { return utilisateur; }
    public void setUtilisateur(Utilisateur utilisateur) { this.utilisateur = utilisateur; }
    public List<Utilisateur> getUtilisateurs() { return utilisateurs; }
    public List<Site> getSites() { return sites; }
}