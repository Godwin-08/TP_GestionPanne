package com.session;

import com.entities.Materiel;
import jakarta.ejb.Stateless;

@Stateless
public class MaterielService extends AbstractService<Materiel> {
    public MaterielService() { super(Materiel.class); }
}