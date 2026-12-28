package radiocare.controllers;

import org.json.JSONException;

import radiocare.entities.RendezVous;

import radiocare.presentation.RendezVousUI;
import radiocare.services.RendezVousServices;

public class RendezVousController {
    public RendezVousUI ui;
    public static RendezVousServices services;

    public RendezVousController(RendezVousUI ui, RendezVousServices services) {
        this.ui = ui;
        this.services = services;
    }

    public static void init() {
        RendezVous m = RendezVousUI.saisirRendezVous();
        services.planifier(m);
    }
    
    public void retirer() throws JSONException {
        String id = RendezVousUI.retirerRendezVous();
        RendezVous f = services.consulter(id);
        services.retirerRendezVous(id);
        System.out.println("Rendez vous retiré!");   
    }

    public void editer() throws JSONException {
        RendezVous f = RendezVousUI.saisirRendezVous();
        services.editerRendezVous(f);   
        System.out.println("Rendez vous édité!");
    }

    public void proprietes() {
        String cin = RendezVousUI.afficherRendezVous();
        RendezVous p = services.consulter(cin);
        RendezVousUI.RendezVousProprietes(p);
    }

}
