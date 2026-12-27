package radiocare.controllers;
import org.json.JSONException;

import radiocare.entities.Patient;
import radiocare.presentation.PatientUI;
import radiocare.services.PatientService;

public class PatientController {
    public PatientUI ui;
    public PatientService service;

    public PatientController(PatientUI ui, PatientService service) {
        this.ui = ui;
        this.service = service;
    }

    public void init() throws JSONException {
        Patient p = PatientUI.saisirPatient();
        service.creerPatient(p);
    }
    public void retirer() throws JSONException {
        String cin = PatientUI.retirerPatient();
        Patient p = service.consulter(cin);
        service.retirerPatient(cin);
        System.out.println("Patient CIN: "+p.getCin()+" retiré!");   
    }

    public void editer() throws JSONException {
        Patient p = PatientUI.saisirPatient();
        service.editerPatient(p);   
        System.out.println("Patient CIN: "+p.getCin()+" édité!");
    }

    public void paiement(double montant) throws JSONException {
        String cin = PatientUI.paiementPatient(montant);
        Patient p = service.consulter(cin);

        service.enregistrerPaiement(p, montant);   
        System.out.println("Patient CIN: "+p.getCin()+" a payé "+montant+"£.");
    }

    public void examen(String id) throws JSONException {
        String cin = PatientUI.examenPatient(id);
        Patient p = service.consulter(cin);

        service.facturerExamen(p, id); 
        System.out.println("Examen id: "+id+" est facturé à Patient CIN: "+p.getCin()+".");
    }

    public void proprietes() {
        String cin = PatientUI.afficherPatient();
        Patient p = service.consulter(cin);
        PatientUI.PatientProprietes(p);
    }
    
}
