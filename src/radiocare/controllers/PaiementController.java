package radiocare.controllers;

import org.json.JSONException;

import radiocare.entities.Paiement;
import radiocare.presentation.PaiementUI;
import radiocare.services.PaiementServices;

public class PaiementController {
    public PaiementUI ui;
    public static PaiementServices service;

    public PaiementController(PaiementUI ui, PaiementServices service) {
        this.ui = ui;
        this.service = service;
    }

    public static void init(){
        Paiement m = PaiementUI.saisirPaiement();
        service.creerPaiement(m);

    }
    public void retirer() throws JSONException {
        String id = PaiementUI.retirerPaiement();
        Paiement p = service.consulter(id);
        service.retirerPaiement(id);
        System.out.println("Paiement retiré!");   
    }

    public void editer() throws JSONException {
        Paiement p = PaiementUI.saisirPaiement();
        service.editerPaiement(p);   
        System.out.println("Paiement édité!");
    }
    
}
