package com.converters;

import com.entities.Site;
import com.session.SiteService;
import jakarta.ejb.EJB;
import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.convert.Converter;
import jakarta.faces.convert.ConverterException;
import jakarta.faces.convert.FacesConverter;
import javax.naming.InitialContext;
import javax.naming.NamingException;

@FacesConverter(value = "siteConverter", forClass = Site.class, managed = true)
public class SiteConverter implements Converter<Site> {

    @EJB
    private SiteService siteService;

    private SiteService getService() {
        if (siteService == null) {
            try {
                siteService = InitialContext.doLookup("java:module/SiteService");
            } catch (NamingException e) {
                throw new ConverterException("Impossible de localiser SiteService", e);
            }
        }
        return siteService;
    }

    @Override
    public Site getAsObject(FacesContext context, UIComponent component, String value) {
        if (value == null || value.isBlank()) {
            return null;
        }
        try {
            return getService().findById(Integer.valueOf(value));
        } catch (NumberFormatException e) {
            throw new ConverterException("ID de site invalide : " + value, e);
        }
    }

    @Override
    public String getAsString(FacesContext context, UIComponent component, Site value) {
        if (value == null || value.getIdSite() == null) {
            return "";
        }
        return String.valueOf(value.getIdSite());
    }
}
