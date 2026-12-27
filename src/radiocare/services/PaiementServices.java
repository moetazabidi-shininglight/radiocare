package radiocare.services;

import java.util.NoSuchElementException;

import org.json.JSONException;

import radiocare.entities.FactureMedicale;
import radiocare.entities.Paiement;
import radiocare.repositories.FactureMedicaleDAO;
import radiocare.repositories.PaiementDAO;

public class PaiementServices {
    private final PaiementDAO dao;

    public PaiementServices(PaiementDAO dao) {
        System.out.println("DAO reçu: "+dao);
        this.dao = dao;
    }
    
    public void enregistrer(Paiement p) throws NoSuchElementException {
        FactureMedicale f;
        try {
            f = FactureMedicaleDAO.trouverParId(p.getNumFacture())
                    .orElseThrow(() -> new NoSuchElementException("Facture introuvable"));
        } catch (NoSuchElementException e) {
            e.printStackTrace();
        }
        if (p.getMontantReçu() <= 0) throw new IllegalArgumentException("Montant invalide");

        dao.ajouterPaiement(p);
    }

    public double totalRecu(String numFacture) {
        double total = 0;
        for (Paiement p : dao.tous()) {
            if (p.getNumFacture().equals(numFacture)) total += p.getMontantReçu();
        }
        return total;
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
