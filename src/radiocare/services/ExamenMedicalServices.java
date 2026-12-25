package radiocare.services;

import radiocare.entities.ExamenMedical;
import radiocare.repositories.ExamenMedicalDAO;

public class ExamenMedicalServices {
    private ExamenMedicalDAO dao;

    public ExamenMedicalServices(ExamenMedicalDAO dao) {
        System.out.println("DAO reçu: "+dao);
        this.dao = dao;
    }
    public double Tarification(ExamenMedical e, int duree) {
        return e.getTarifHT()*(0.2*e.getDureeEstimeMinutes());
    }
}
