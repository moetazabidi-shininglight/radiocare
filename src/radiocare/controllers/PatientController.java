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
    public void proprietes(Patient p) {
        PatientUI.PatientProprietes(p);
    }
    
}
