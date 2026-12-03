package com.session;

import com.entities.Utilisateur;
import jakarta.ejb.Stateless;

@Stateless
public class UtilisateurService extends AbstractService<Utilisateur> {
    public UtilisateurService() { super(Utilisateur.class); }
}