package radiocare.controllers;

import org.json.JSONException;

import radiocare.entities.Paiement;
import radiocare.presentation.PaiementUI;
import radiocare.repositories.PaiementDAO;
import radiocare.services.PaiementServices;

public class PaiementController {
    public PaiementUI ui;
    public PaiementServices service;

    public PaiementController(PaiementUI ui, PaiementServices service) {
        this.ui = ui;
        this.service = service;
    }

    public static void init(){
        Paiement m = PaiementUI.saisirPaiement();
        PaiementDAO dao = new PaiementDAO("paiement.json");
        PaiementServices service = new PaiementServices(dao);

    }
    public void retirer() throws JSONException {
        String cin = PaiementUI.retirerPaiement();
        service.retirerPaiement(cin);
        System.out.println("Paiement retiré!");   
    }

    public void editer() throws JSONException {
        String cin = PaiementUI.retirerPaiement();
        Paiement p = service.consulter(cin);
        service.editerPaiement(p);   
        System.out.println("Paiement édité!");
    }
    
}
