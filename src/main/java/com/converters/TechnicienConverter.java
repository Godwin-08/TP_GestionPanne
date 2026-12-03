package com.converters;

import com.entities.Technicien;
import com.session.TechnicienService;
import jakarta.ejb.EJB;
import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.convert.Converter;
import jakarta.faces.convert.FacesConverter;

@FacesConverter(forClass = Technicien.class, managed = true)
public class TechnicienConverter implements Converter<Technicien> {

    @EJB
    private TechnicienService technicienService;

    @Override
    public Technicien getAsObject(FacesContext ctx, UIComponent comp, String value) {
        if (value == null || value.isEmpty()) return null;
        return technicienService.findById(Integer.valueOf(value));
    }

    @Override
    public String getAsString(FacesContext ctx, UIComponent comp, Technicien t) {
        if (t == null || t.getIdTechnicien() == null) return "";
        return t.getIdTechnicien().toString();
    }
}