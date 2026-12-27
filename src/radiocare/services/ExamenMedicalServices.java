package radiocare.services;

import java.util.NoSuchElementException;

import org.json.JSONException;

import radiocare.entities.ExamenMedical;
import radiocare.repositories.ExamenMedicalDAO;

public class ExamenMedicalServices {
    private final ExamenMedicalDAO dao;

    public ExamenMedicalServices(ExamenMedicalDAO dao) {
        System.out.println("DAO reçu: "+dao);
        this.dao = dao;
    }
    
    public double Tarification(ExamenMedical e, int duree) {
        return e.getTarifHT()*(0.2*e.getDureeEstimeMinutes());
    }

    //CRUD
    public ExamenMedical consulter(String id) {
        return dao.trouverParId(id)
                .orElseThrow(() -> new NoSuchElementException("Examen medical introuvable : " + id));    
    }
    public void creerExamenMedical(ExamenMedical p) throws JSONException {
        if (dao.trouverParId(p.getId_exam()).isPresent()) {
            throw new IllegalStateException("Un Examen medical existe déjà avec ce ID.");
        }
        p.changerTarif(Tarification(p, p.getDureeEstimeMinutes()));
        dao.ajouterExamenMedical(p);
    }
    public void retirerExamenMedical(String id) throws JSONException {
        consulter(id);
        dao.supprimerExamenMedical(id);
    }
    public void editerExamenMedical(ExamenMedical p) throws JSONException {
        consulter(p.getId_exam());
        dao.modifierExamenMedical(p);
    }
}
