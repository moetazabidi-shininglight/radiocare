package radiocare.services;

import java.util.NoSuchElementException;

import org.json.JSONException;

import radiocare.entities.ExamenMedical;
import radiocare.entities.FactureMedicale;
import radiocare.entities.RendezVous;
import radiocare.repositories.FactureMedicaleDAO;

public class FactureMedicaleServices {
    private final FactureMedicaleDAO dao;

    public FactureMedicaleServices(FactureMedicaleDAO dao) {
        System.out.println("DAO reçu: "+dao);
        this.dao = dao;
    }
    
    public FactureMedicale genererPourRdv(RendezVous rdv, ExamenMedical examen, double tauxAssurance) {
        FactureMedicale f = new FactureMedicale();
        f.setId_patient(rdv.getId_patient());
        f.setId_rdv(rdv.getId_rdv());
        f.calculer(examen.getTarifHT(), tauxAssurance);
        dao.ajouterFactureMedicale(f);
        return f;
    }

    public double soldeDuPatient(String idPatient) {
        double du = 0;
        for (FactureMedicale f : dao.tous()) {
            if (f.getId_patient().equals(idPatient)) {
                du += f.getPartPatient();
            }
        }
        return du;
    }

    //CRUD
    public FactureMedicale consulter(String id) {
        return FactureMedicaleDAO.trouverParId(id)
                .orElseThrow(() -> new NoSuchElementException("Facture medicale introuvable : " + id));    
    }
    public void creerFactureMedicale(FactureMedicale c) throws JSONException {
        if (FactureMedicaleDAO.trouverParId(c.getNum()).isPresent()) {
            throw new IllegalStateException("Une facture medicale existe déjà avec ce ID.");
        }
        if (!FactureMedicaleDAO.trouverParId(c.getId_patient()).isPresent()) {
            throw new IllegalStateException("Aucun patient posesse ce ID.");
        }
        if (!FactureMedicaleDAO.trouverParId(c.getId_rdv()).isPresent()) {
            throw new IllegalStateException("Aucun RDV posesse ce ID.");
        }
        dao.ajouterFactureMedicale(c);
    }
    public void retirerFactureMedicale(String id) throws JSONException {
        consulter(id);
        dao.supprimerFactureMedical(id);
    }
    public void editerFactureMedicale(FactureMedicale c) throws JSONException {
        consulter(c.getNum());
        dao.modifierFactureMedical(c);
    }
}
