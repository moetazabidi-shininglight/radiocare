package radiocare.services;

import java.util.NoSuchElementException;

import org.json.JSONException;

import radiocare.entities.RendezVous;
import radiocare.repositories.RendezVousDAO;

public class RendezVousServices {
    private final RendezVousDAO dao;

    public RendezVousServices(RendezVousDAO dao) {
        System.out.println("DAO reçu: "+dao);
        this.dao = dao;
    }
    public RendezVous consulter(String Id_rdv) {
        return dao.trouverParId(Id_rdv)
                .orElseThrow(() -> new NoSuchElementException("RendezVous introuvable : " + Id_rdv));    
    }
    public void creerRendezVous(RendezVous p) throws JSONException {
        if (dao.trouverParId(p.getId_rdv()).isPresent()) {
            throw new IllegalStateException("Un RendezVous existe déjà avec ce Id_rdv.");
        }
        dao.ajouterRendezVous(p);
    }
    public void retirerRendezVous(String Id_rdv) throws JSONException {
        consulter(Id_rdv);
        dao.supprimerRendezVous(Id_rdv);
    }
    public void editerRendezVous(RendezVous p) throws JSONException {
        consulter(p.getId_rdv());
        dao.modifierRendezVous(p);
    }
}
