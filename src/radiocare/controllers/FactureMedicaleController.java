package radiocare.controllers;

import org.json.JSONException;

import radiocare.entities.ExamenMedical;
import radiocare.entities.FactureMedicale;
import radiocare.presentation.FactureMedicaleUI;
import radiocare.services.FactureMedicaleServices;

public class FactureMedicaleController {
    public FactureMedicaleUI ui;
    public static FactureMedicaleServices services;

    public FactureMedicaleController(FactureMedicaleUI ui, FactureMedicaleServices services) {
        this.ui = ui;
        this.services = services;
    }

    public static void init() {
        FactureMedicale m = FactureMedicaleUI.saisirFactureMedical();
        services.creerFactureMedicale(m);
    }
    public void proprietes() {
        String id = FactureMedicaleUI.afficherFactureMedical();
        FactureMedicale f = services.consulter(id);
        FactureMedicaleUI.FactureMedicaleProprietes(f);
    }
    public void retirer() throws JSONException {
        String id = FactureMedicaleUI.retirerFactureMedicale();
        services.retirerFactureMedicale(id);
        System.out.println("Facture Medicale retiré!");
    }

}
