package radiocare.controllers;

import org.json.JSONException;

import radiocare.entities.CompteRenduMedical;
import radiocare.entities.Patient;
import radiocare.presentation.CompteRenduMedicalUI;
import radiocare.presentation.PatientUI;
import radiocare.services.CompteRenduMedicalServices;

public class CompteRenduMedicalController {
    public CompteRenduMedicalUI ui;
    public static CompteRenduMedicalServices services;

    public CompteRenduMedicalController(CompteRenduMedicalUI ui, CompteRenduMedicalServices services) {
        this.ui = ui;
        this.services = services;
    }

    public static void init() {
        CompteRenduMedical m = CompteRenduMedicalUI.saisirCompteRenduMedical();
        services.creerCompteRenduMedical(m);
    }

    public void retirer() throws JSONException {
        String id = CompteRenduMedicalUI.retirerCompteRenduMedical();
        services.retirerCompteRenduMedical(id);
        System.out.println("CompteRendu Medical retiré!");   
    }

    public void editer() throws JSONException {
        CompteRenduMedical f = CompteRenduMedicalUI.saisirCompteRenduMedical();
        services.editerCompteRenduMedical(f);
        System.out.println("CompteRendu Medical édité!");
    }

    public void proprietes() {
        String id = CompteRenduMedicalUI.afficherCompteRenduMedical();
        CompteRenduMedical p = services.consulter(id);
        CompteRenduMedicalUI.CompteRenduMedicalProprietes(p);
    }

}
