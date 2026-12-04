package com.converters;

import com.entities.Utilisateur;
import com.session.UtilisateurService;
import jakarta.ejb.EJB;
import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.convert.Converter;
import jakarta.faces.convert.ConverterException;
import jakarta.faces.convert.FacesConverter;
import javax.naming.InitialContext;
import javax.naming.NamingException;

@FacesConverter(value = "utilisateurConverter", forClass = Utilisateur.class, managed = true)
public class UtilisateurConverter implements Converter<Utilisateur> {

    @EJB
    private UtilisateurService utilisateurService;

    private UtilisateurService getService() {
        if (utilisateurService == null) {
            try {
                utilisateurService = InitialContext.doLookup("java:module/UtilisateurService");
            } catch (NamingException e) {
                throw new ConverterException("Impossible de localiser UtilisateurService", e);
            }
        }
        return utilisateurService;
    }

    @Override
    public Utilisateur getAsObject(FacesContext context, UIComponent component, String value) {
        if (value == null || value.isBlank()) {
            return null;
        }
        try {
            return getService().findById(Integer.valueOf(value));
        } catch (NumberFormatException e) {
            throw new ConverterException("ID d'utilisateur invalide : " + value, e);
        }
    }

    @Override
    public String getAsString(FacesContext context, UIComponent component, Utilisateur value) {
        if (value == null || value.getIdUtilisateur() == null) {
            return "";
        }
        return String.valueOf(value.getIdUtilisateur());
    }
}
