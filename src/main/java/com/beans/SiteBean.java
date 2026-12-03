package com.beans;

import com.entities.Site;
import com.session.SiteService;
import jakarta.annotation.PostConstruct;
import jakarta.ejb.EJB;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.List;

@Named
@ViewScoped
public class SiteBean implements Serializable {

    @EJB
    private SiteService siteService;

    private Site site = new Site();   // l'objet du formulaire
    private List<Site> sites;         // la liste du tableau

    @PostConstruct
    public void init() {
        sites = siteService.findAll();
    }

    // Créer ou modifier (selon si l'id existe)
    public void save() {
        if (site.getIdSite() == null) {
            siteService.create(site);
        } else {
            siteService.update(site);
        }
        site = new Site();
        sites = siteService.findAll();
    }

    // Charger un site dans le formulaire pour le modifier
    public void edit(Site s) {
        site = s;
    }

    public void delete(Site s) {
        siteService.delete(s);
        sites = siteService.findAll();
    }

    public void cancel() {
        site = new Site();
    }

    public Site getSite() { return site; }
    public void setSite(Site site) { this.site = site; }
    public List<Site> getSites() { return sites; }
}