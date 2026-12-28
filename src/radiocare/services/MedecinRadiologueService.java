package radiocare.services;

import java.util.NoSuchElementException;

import org.json.JSONException;

import radiocare.entities.MedecinRadiologue;
import radiocare.repositories.MedecinRadiologueDAO;

public class MedecinRadiologueService {
    private final MedecinRadiologueDAO dao;

    public MedecinRadiologueService(MedecinRadiologueDAO dao) {
        System.out.println("DAO reçu: "+dao);
        this.dao = dao;
    }

    public MedecinRadiologue consulter(String id) {
        return dao.trouverParId(id)
                .orElseThrow(() -> new NoSuchElementException("Medecin introuvable : " + id));    
    }
    public void creerMedecinRadiologueMedical(MedecinRadiologue c) throws JSONException {
        if (dao.trouverParId(c.getId_medecin()).isPresent()) {
            throw new IllegalStateException("Un medecin déja existe avec ce ID.");
        }
        dao.ajouterMedecinRadiologue(c);
    }
    public void retirerMedecinRadiologue(String id) throws JSONException {
        consulter(id);
        dao.supprimerMedecinRadiologue(id);
    }
    public void editerMedecinRadiologue(MedecinRadiologue c) throws JSONException {
        consulter(c.getId_medecin());
        dao.modifierMedecinRadiologue(c);
    }

    public double CalculHonoraires(MedecinRadiologue medecin, int actes) {
        return medecin.getTrafiPourcentageActe()*actes;
    }
}
