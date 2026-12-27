package radiocare.controllers;

import org.json.JSONException;

import radiocare.entities.FactureMedicale;
import radiocare.presentation.FactureMedicaleUI;
import radiocare.repositories.FactureMedicaleDAO;
import radiocare.services.FactureMedicaleServices;

public class FactureMedicaleController {
    public FactureMedicaleUI ui;
    public FactureMedicaleServices services;

    public FactureMedicaleController(FactureMedicaleUI ui, FactureMedicaleServices services) {
        this.ui = ui;
        this.services = services;
    }

    public static void init() {
        FactureMedicale m = FactureMedicaleUI.saisirFactureMedicale();
        FactureMedicaleDAO dao = new FactureMedicaleDAO("facturemedicale.json");
        FactureMedicaleServices services = new FactureMedicaleServices(dao);
    }
    public void proprietes(FactureMedicale m) {
        FactureMedicaleUI.FactureMedicaleProprietes(m);
    }
    public void retirer() throws JSONException {
        String id = FactureMedicaleUI.retirerFactureMedicale();
        services.retirerFactureMedicale(id);
        System.out.println("Facture Medicale retiré!");   
    }

    public void editer() throws JSONException {
        String id = FactureMedicaleUI.retirerFactureMedicale();
        FactureMedicale f = services.consulter(id);
        services.editerFactureMedicale(f);   
        System.out.println("Facture Medicale édité!");
    }
}
