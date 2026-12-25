package radiocare.controllers;

import radiocare.entities.ExamenMedical;
import radiocare.presentation.ExamenMedicalUI;
import radiocare.repositories.ExamenMedicalDAO;
import radiocare.services.ExamenMedicalServices;

public class ExamenMedicalController {
    public ExamenMedicalUI ui;
    public ExamenMedicalServices services;

    public ExamenMedicalController(ExamenMedicalUI ui, ExamenMedicalServices services) {
        this.ui = ui;
        this.services = services;
    }

    public static void init() {
        ExamenMedical m = ExamenMedicalUI.saisirExamenMedical();
        ExamenMedicalDAO dao = new ExamenMedicalDAO("examenmedical.json");
        ExamenMedicalServices services = new ExamenMedicalServices(dao);
    }
    public void proprietes(ExamenMedical m) {
        ExamenMedicalUI.ExamenMedicalProprietes(m);
    }
}
