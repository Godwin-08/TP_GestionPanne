package com.converters;

import com.entities.Materiel;
import com.session.MaterielService;
import jakarta.ejb.EJB;
import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.convert.Converter;
import jakarta.faces.convert.FacesConverter;

@FacesConverter(forClass = Materiel.class, managed = true)
public class MaterielConverter implements Converter<Materiel> {

    @EJB
    private MaterielService materielService;

    @Override
    public Materiel getAsObject(FacesContext ctx, UIComponent comp, String value) {
        if (value == null || value.isEmpty()) return null;
        return materielService.findById(Integer.valueOf(value));
    }

    @Override
    public String getAsString(FacesContext ctx, UIComponent comp, Materiel m) {
        if (m == null || m.getIdMateriel() == null) return "";
        return m.getIdMateriel().toString();
    }
}