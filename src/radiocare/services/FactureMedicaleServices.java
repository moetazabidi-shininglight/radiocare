package radiocare.services;

import java.util.NoSuchElementException;

import org.json.JSONException;

import radiocare.entities.FactureMedicale;
import radiocare.repositories.FactureMedicaleDAO;

public class FactureMedicaleServices {
    private final FactureMedicaleDAO dao;

    public FactureMedicaleServices(FactureMedicaleDAO dao) {
        System.out.println("DAO reçu: "+dao);
        this.dao = dao;
    }
    //CRUD
    public FactureMedicale consulter(String id) {
        return dao.trouverParId(id)
                .orElseThrow(() -> new NoSuchElementException("Facture medicale introuvable : " + id));    
    }
    public void creerFactureMedicale(FactureMedicale c) throws JSONException {
        if (dao.trouverParId(c.getNum()).isPresent()) {
            throw new IllegalStateException("Un Facture medicale existe déjà avec ce ID.");
        }
        dao.ajouterFactureMedicale(c);
    }
    public void retirerFactureMedicale(String id) throws JSONException {
        consulter(id);
        dao.supprimerFactureMedicale(id);
    }
    public void editerFactureMedicale(FactureMedicale c) throws JSONException {
        consulter(c.getNum());
        dao.modifierFactureMedicale(c);
    }
}
