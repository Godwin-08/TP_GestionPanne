package com.converters;

import com.entities.Materiel;
import com.session.MaterielService;
import jakarta.ejb.EJB;
import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.convert.Converter;
import jakarta.faces.convert.ConverterException;
import jakarta.faces.convert.FacesConverter;
import javax.naming.InitialContext;
import javax.naming.NamingException;

@FacesConverter(value = "materielConverter", forClass = Materiel.class, managed = true)
public class MaterielConverter implements Converter<Materiel> {

    @EJB
    private MaterielService materielService;

    private MaterielService getService() {
        if (materielService == null) {
            try {
                materielService = InitialContext.doLookup("java:module/MaterielService");
            } catch (NamingException e) {
                throw new ConverterException("Impossible de localiser MaterielService", e);
            }
        }
        return materielService;
    }

    @Override
    public Materiel getAsObject(FacesContext context, UIComponent component, String value) {
        if (value == null || value.isBlank()) {
            return null;
        }
        try {
            return getService().findById(Integer.valueOf(value));
        } catch (NumberFormatException e) {
            throw new ConverterException("ID de matériel invalide : " + value, e);
        }
    }

    @Override
    public String getAsString(FacesContext context, UIComponent component, Materiel value) {
        if (value == null || value.getIdMateriel() == null) {
            return "";
        }
        return String.valueOf(value.getIdMateriel());
    }
}
