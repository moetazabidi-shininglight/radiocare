package radiocare.services;
import java.util.NoSuchElementException;

import org.json.JSONException;

import radiocare.entities.*;
import radiocare.repositories.ExamenMedicalDAO;
import radiocare.repositories.PatientDAO;

public class PatientService {
    private final PatientDAO dao;
    private final ExamenMedicalDAO examDAO;

    public PatientService(PatientDAO dao, ExamenMedicalDAO examDAO) {
        System.out.println("DAO reçu: "+dao);
        this.examDAO=examDAO;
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
    public void facturerExamen(Patient p, String id) throws JSONException {
        ExamenMedical examen = examDAO.trouverParId(id)
            .orElseThrow(() -> new NoSuchElementException("Examen introuvable : " + id));

        p.AjouterExamenID(id);
        p.debiter(examen.getTarifHT());
        editerPatient(p);
    }
}
