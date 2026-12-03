package com.session;

import com.entities.Technicien;
import jakarta.ejb.Stateless;

@Stateless
public class TechnicienService extends AbstractService<Technicien> {
    public TechnicienService() { super(Technicien.class); }
}