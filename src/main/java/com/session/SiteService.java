package com.session;

import com.entities.Site;
import jakarta.ejb.Stateless;

@Stateless
public class SiteService extends AbstractService<Site> {
    public SiteService() { super(Site.class); }
}