package com.converters;

import com.entities.Utilisateur;
import com.session.UtilisateurService;
import jakarta.ejb.EJB;
import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.convert.Converter;
import jakarta.faces.convert.FacesConverter;

@FacesConverter(forClass = Utilisateur.class, managed = true)
public class UtilisateurConverter implements Converter<Utilisateur> {

    @EJB
    private UtilisateurService utilisateurService;

    @Override
    public Utilisateur getAsObject(FacesContext ctx, UIComponent comp, String value) {
        if (value == null || value.isEmpty()) return null;
        return utilisateurService.findById(Integer.valueOf(value));
    }

    @Override
    public String getAsString(FacesContext ctx, UIComponent comp, Utilisateur u) {
        if (u == null || u.getIdUtilisateur() == null) return "";
        return u.getIdUtilisateur().toString();
    }
}