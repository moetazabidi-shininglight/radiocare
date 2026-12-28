package radiocare.services;

import java.util.List;
import java.util.NoSuchElementException;

import org.json.JSONException;

import radiocare.entities.CompteRenduMedical;
import radiocare.repositories.CompteRenduMedicalDAO;

public class CompteRenduMedicalServices {
    private final CompteRenduMedicalDAO dao;

    public CompteRenduMedicalServices(CompteRenduMedicalDAO dao) {
        System.out.println("DAO reçu: "+dao);
        this.dao = dao;
    }

    public List<CompteRenduMedical> urgents() {
        return dao.tous().stream()
                .filter(c -> c.getCode_res().equals("Urgent"))
                .toList();
    }

    //CRUD
    public CompteRenduMedical consulter(String id) {
        return dao.trouverParId(id)
                .orElseThrow(() -> new NoSuchElementException("Examen medical introuvable : " + id));    
    }
    public void creerCompteRenduMedical(CompteRenduMedical c) throws JSONException {
        if (dao.trouverParId(c.getId_crm()).isPresent()) {
            throw new IllegalStateException("Un Compte Rendu medical existe déjà avec ce ID.");
        }
        if (!dao.trouverParId(c.getId_rdv()).isPresent()) {
            throw new IllegalStateException("Aucun RDV posesse ce ID.");
        }
        dao.ajouterCompteRenduMedical(c);
    }
    public void retirerCompteRenduMedical(String id) throws JSONException {
        consulter(id);
        dao.supprimerCompteRenduMedical(id);
    }
    public void editerCompteRenduMedical(CompteRenduMedical c) throws JSONException {
        consulter(c.getId_crm());
        dao.modifierCompteRenduMedical(c);
    }
}
