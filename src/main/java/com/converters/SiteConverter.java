package com.converters;

import com.entities.Site;
import com.session.SiteService;
import jakarta.ejb.EJB;
import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.convert.Converter;
import jakarta.faces.convert.FacesConverter;

@FacesConverter(forClass = Site.class, managed = true)
public class SiteConverter implements Converter<Site> {

    @EJB
    private SiteService siteService;

    // Texte (id) → objet Site : quand tu valides le formulaire
    @Override
    public Site getAsObject(FacesContext ctx, UIComponent comp, String value) {
        if (value == null || value.isEmpty()) return null;
        return siteService.findById(Integer.valueOf(value));
    }

    // Objet Site → texte (id) : pour afficher la liste
    @Override
    public String getAsString(FacesContext ctx, UIComponent comp, Site site) {
        if (site == null || site.getIdSite() == null) return "";
        return site.getIdSite().toString();
    }
}