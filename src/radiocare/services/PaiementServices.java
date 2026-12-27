package radiocare.services;

import java.util.NoSuchElementException;

import org.json.JSONException;

import radiocare.entities.Paiement;
import radiocare.repositories.PaiementDAO;

public class PaiementServices {
    private final PaiementDAO dao;

    public PaiementServices(PaiementDAO dao) {
        System.out.println("DAO reçu: "+dao);
        this.dao = dao;
    }
    
    //CRUD
    public Paiement consulter(String id) {
        return dao.trouverParId(id)
                .orElseThrow(() -> new NoSuchElementException("Paiement introuvable : " + id));    
    }
    public void creerPaiement(Paiement p) throws JSONException {
        if (dao.trouverParId(p.getId()).isPresent()) {
            throw new IllegalStateException("Un Paiement existe déjà avec ce ID.");
        }
        dao.ajouterPaiement(p);
    }
    public void retirerPaiement(String id) throws JSONException {
        consulter(id);
        dao.supprimerPaiement(id);
    }
    public void editerPaiement(Paiement p) throws JSONException {
        consulter(p.getId());
        dao.modifierPaiement(p);
    }
}
