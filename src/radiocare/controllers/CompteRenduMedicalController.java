package radiocare.controllers;

import org.json.JSONException;

import radiocare.entities.CompteRenduMedical;
import radiocare.presentation.CompteRenduMedicalUI;
import radiocare.repositories.CompteRenduMedicalDAO;
import radiocare.services.CompteRenduMedicalServices;

public class CompteRenduMedicalController {
    public CompteRenduMedicalUI ui;
    public CompteRenduMedicalServices services;

    public CompteRenduMedicalController(CompteRenduMedicalUI ui, CompteRenduMedicalServices services) {
        this.ui = ui;
        this.services = services;
    }

    public static void init() {
        CompteRenduMedical m = CompteRenduMedicalUI.saisirCompteRenduMedical();
        CompteRenduMedicalDAO dao = new CompteRenduMedicalDAO("compterendumedical.json");
        CompteRenduMedicalServices services = new CompteRenduMedicalServices(dao);
    }

    public void retirer() throws JSONException {
        String id = CompteRenduMedicalUI.retirerCompteRenduMedical();
        services.retirerCompteRenduMedical(id);
        System.out.println("CompteRendu Medical retiré!");   
    }

    public void editer() throws JSONException {
        String id = CompteRenduMedicalUI.retirerCompteRenduMedical();
        CompteRenduMedical f = services.consulter(id);
        services.editerCompteRenduMedical(f);   
        System.out.println("CompteRendu Medical édité!");
    }
}
