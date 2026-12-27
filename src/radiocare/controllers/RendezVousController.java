package radiocare.controllers;

import org.json.JSONException;

import radiocare.entities.RendezVous;
import radiocare.presentation.RendezVousUI;
import radiocare.repositories.RendezVousDAO;
import radiocare.services.RendezVousServices;

public class RendezVousController {
    public RendezVousUI ui;
    public RendezVousServices services;

    public RendezVousController(RendezVousUI ui, RendezVousServices services) {
        this.ui = ui;
        this.services = services;
    }

    public static void init() {
        RendezVous m = RendezVousUI.saisirRendezVous();
        RendezVousDAO dao = new RendezVousDAO("rendezvous.json");
        RendezVousServices services = new RendezVousServices(dao);
    }
    
    public void retirer() throws JSONException {
        String id = RendezVousUI.retirerRendezVous();
        services.retirerRendezVous(id);
        System.out.println("Rendez vous retiré!");   
    }

    public void editer() throws JSONException {
        String id = RendezVousUI.retirerRendezVous();
        RendezVous f = services.consulter(id);
        services.editerRendezVous(f);   
        System.out.println("Rendez vous édité!");
    }
}
