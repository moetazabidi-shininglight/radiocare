package radiocare.services;
import java.util.NoSuchElementException;

import org.json.JSONException;

import radiocare.entities.*;
import radiocare.repositories.PatientDAO;

public class PatientService {
    private final PatientDAO dao;

    public PatientService(PatientDAO dao) {
        System.out.println("DAO reçu: "+dao);
        this.dao = dao;
    }
    public Patient consulter(String CIN) {
        return dao.trouverParId(CIN)
                .orElseThrow(() -> new NoSuchElementException("Patient introuvable : " + CIN));    
    }
    public void creerPatient(Patient p) throws JSONException {
        if (dao.trouverParId(p.getCin()).isPresent()) {
            throw new IllegalStateException("Un patient existe déjà avec ce CIN.");
        }
        dao.ajouterPatient(p);
    }
    public void retirerPatient(String CIN) throws JSONException {
        consulter(CIN);
        dao.supprimerPatient(CIN);
    }
    public void editerPatient(Patient p) throws JSONException {
        consulter(p.getCin());
        dao.modifierPatient(p);
    }
    public void enregistrerPaiement(Patient p, double montant) throws JSONException {
        p.crediter(montant);
        editerPatient(p);
    }
    public void facturerExamen(Patient p, String id, double montant) throws JSONException {
        p.AjouterExamenID(id);
        p.debiter(montant);
        editerPatient(p);
    }
}
