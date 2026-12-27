package radiocare.controllers;

import org.json.JSONException;

import radiocare.entities.ExamenMedical;
import radiocare.presentation.ExamenMedicalUI;
import radiocare.services.ExamenMedicalServices;

public class ExamenMedicalController {
    public ExamenMedicalUI ui;
    public ExamenMedicalServices services;

    public ExamenMedicalController(ExamenMedicalUI ui, ExamenMedicalServices services) {
        this.ui = ui;
        this.services = services;
    }

    public void init() throws JSONException{
        ExamenMedical m = ExamenMedicalUI.saisirExamenMedical();
        services.creerExamenMedical(m);
    }

    public void proprietes() {
        String id = ExamenMedicalUI.afficherExamenMedical();
        ExamenMedical p = services.consulter(id);
        ExamenMedicalUI.ExamenMedicalProprietes(p);
    }

    public void retirer() throws JSONException {
        String id = ExamenMedicalUI.retirerExamenMedical();
        services.retirerExamenMedical(id);
        System.out.println("Examen Medical id: "+id+" annulé!");   
    }

    public void editer() throws JSONException {
        ExamenMedical f = ExamenMedicalUI.saisirExamenMedical();
        services.editerExamenMedical(f);   
        System.out.println("Examen Medical "+f.getId_exam()+" édité!");
    }
}
