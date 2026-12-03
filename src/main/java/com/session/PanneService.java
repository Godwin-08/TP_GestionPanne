package com.session;

import com.entities.Panne;
import com.entities.StatutPanne;
import jakarta.ejb.Stateless;
import java.util.Date;
import java.util.List;

@Stateless
public class PanneService extends AbstractService<Panne> {

    public PanneService() { super(Panne.class); }

    // Déclarer : statut et date mis automatiquement
    public void declarer(Panne p) {
        p.setStatut(StatutPanne.DECLAREE);
        p.setDatePanne(new Date());
        em.persist(p);
    }

    // Filtre par statut (page liste)
    public List<Panne> findByStatut(StatutPanne statut) {
        return em.createQuery(
                "SELECT p FROM Panne p WHERE p.statut = :s ORDER BY p.datePanne DESC", Panne.class)
                .setParameter("s", statut)
                .getResultList();
    }

    // Tableau de bord (page d'accueil)
    public List<Panne> findEnCours() {
        return findByStatut(StatutPanne.EN_COURS);
    }

    // Workflow : passe au statut suivant
    public void avancerStatut(Integer idPanne) {
        Panne p = em.find(Panne.class, idPanne);
        switch (p.getStatut()) {
            case DECLAREE: p.setStatut(StatutPanne.EN_COURS); break;
            case EN_COURS: p.setStatut(StatutPanne.RESOLUE);  break;
            case RESOLUE:  p.setStatut(StatutPanne.CLOTUREE); break;
            default: throw new IllegalStateException("Panne déjà clôturée");
        }
    }
}