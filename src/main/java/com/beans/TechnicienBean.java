package com.beans;

import com.entities.Technicien;
import com.session.TechnicienService;
import jakarta.annotation.PostConstruct;
import jakarta.ejb.EJB;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.List;

@Named
@ViewScoped
public class TechnicienBean implements Serializable {

    @EJB
    private TechnicienService technicienService;

    private Technicien technicien = new Technicien();
    private List<Technicien> techniciens;

    @PostConstruct
    public void init() {
        techniciens = technicienService.findAll();
    }

    public void save() {
        if (technicien.getIdTechnicien() == null) {
            technicienService.create(technicien);
        } else {
            technicienService.update(technicien);
        }
        technicien = new Technicien();
        techniciens = technicienService.findAll();
    }

    public void edit(Technicien t) {
        technicien = t;
    }

    public void delete(Technicien t) {
        technicienService.delete(t);
        techniciens = technicienService.findAll();
    }

    public void cancel() {
        technicien = new Technicien();
    }

    public Technicien getTechnicien() { return technicien; }
    public void setTechnicien(Technicien technicien) { this.technicien = technicien; }
    public List<Technicien> getTechniciens() { return techniciens; }
}