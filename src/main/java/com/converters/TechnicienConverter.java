package com.converters;

import com.entities.Technicien;
import com.session.TechnicienService;
import jakarta.ejb.EJB;
import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.convert.Converter;
import jakarta.faces.convert.ConverterException;
import jakarta.faces.convert.FacesConverter;
import javax.naming.InitialContext;
import javax.naming.NamingException;

@FacesConverter(value = "technicienConverter", forClass = Technicien.class, managed = true)
public class TechnicienConverter implements Converter<Technicien> {

    @EJB
    private TechnicienService technicienService;

    private TechnicienService getService() {
        if (technicienService == null) {
            try {
                technicienService = InitialContext.doLookup("java:module/TechnicienService");
            } catch (NamingException e) {
                throw new ConverterException("Impossible de localiser TechnicienService", e);
            }
        }
        return technicienService;
    }

    @Override
    public Technicien getAsObject(FacesContext context, UIComponent component, String value) {
        if (value == null || value.isBlank()) {
            return null;
        }
        try {
            return getService().findById(Integer.valueOf(value));
        } catch (NumberFormatException e) {
            throw new ConverterException("ID de technicien invalide : " + value, e);
        }
    }

    @Override
    public String getAsString(FacesContext context, UIComponent component, Technicien value) {
        if (value == null || value.getIdTechnicien() == null) {
            return "";
        }
        return String.valueOf(value.getIdTechnicien());
    }
}
