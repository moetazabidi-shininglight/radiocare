package radiocare.services;

import java.util.NoSuchElementException;

import org.json.JSONException;

import radiocare.entities.ManipulateurRadio;
import radiocare.repositories.ManipulateurRadioDAO;

public class ManipulateurRadioService {
    private final ManipulateurRadioDAO dao;

    public ManipulateurRadioService(ManipulateurRadioDAO dao) {
        System.out.println("DAO reçu: "+dao);
        this.dao = dao;
    }

    public ManipulateurRadio consulter(String id) {
        return dao.trouverParId(id)
                .orElseThrow(() -> new NoSuchElementException("Manipulateur introuvable : " + id));    
    }
    public void creerManipulateurRadioMedical(ManipulateurRadio c) throws JSONException {
        if (dao.trouverParId(c.getId_manip()).isPresent()) {
            throw new IllegalStateException("Un manipulateur déja existe avec ce ID.");
        }
        dao.ajouterManipulateurRadio(c);
    }
    public void retirerManipulateurRadio(String id) throws JSONException {
        consulter(id);
        dao.supprimerManipulateurRadio(id);
    }
    public void editerManipulateurRadio(ManipulateurRadio c) throws JSONException {
        consulter(c.getId_medecin());
        dao.modifierManipulateurRadio(c);
    }

    public double CalculSalaireMensuel(ManipulateurRadio m, int heuresGardes, int actes) {
        return (heuresGardes)/720+actes;
    }

}
