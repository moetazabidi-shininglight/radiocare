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

    public void planifier(RendezVous rdv) {
    for (RendezVous r : dao.tous()) {
        if (r.getStatut().equals("Annulé")) 
            continue;
        if (!rdv.chevauche(r)) 
            continue;
        if (r.getId_salle().equals(rdv.getId_salle()))
            throw new IllegalStateException("Salle deja occupee");
        if (r.getId_medecin().equals(rdv.getId_medecin()))
            throw new IllegalStateException("Medecin deja occupe");
        if (r.getId_manip().equals(rdv.getId_manip()))
            throw new IllegalStateException("Manipulateur deja occupe");
        if (r.getId_patient().equals(rdv.getId_patient()))
            throw new IllegalStateException("Patient deja en rendez-vous");
    }
    dao.ajouterRendezVous(rdv);
}

    public RendezVous consulter(String Id_rdv) {
        return dao.trouverParId(Id_rdv)
                .orElseThrow(() -> new NoSuchElementException("RendezVous introuvable : " + Id_rdv));    
    }
    public void creerRendezVous(RendezVous p) throws JSONException {
        if (dao.trouverParId(p.getId_rdv()).isPresent()) {
            throw new IllegalStateException("Un RendezVous existe déjà avec ce Id.");
        }
        if (!dao.trouverParId(p.getId_patient()).isPresent()) {
            throw new IllegalStateException("Aucun patient posesse ce ID.");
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
