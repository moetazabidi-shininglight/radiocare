import org.json.JSONException;

import radiocare.controllers.*;
import radiocare.entities.*;
import radiocare.presentation.*;
import radiocare.repositories.*;
import radiocare.services.*;

public class Main {
    public static void main(String[] args) throws JSONException{
        //PatientDAO dao = new PatientDAO("patients.json");
        //PatientService ps = new PatientService(dao);
        //PatientUI ui = new PatientUI();
        //PatientController p = new PatientController(ui, ps);
        //p.init();
        System.out.println("****************RADIOCARE****************\n");
        System.out.println("===================MENU==================");
        System.out.println("1- Patient");
        System.out.println("2- MedecinRadiologue");
        System.out.println("3- ManipulateurRadio");
        System.out.println("4- EquipementImagerie");
        System.out.println("5- SalleRadiologie");
        System.out.println("6- ExamenMedical");
        System.out.println("7- RendezVous");
        System.out.println("8- CompteRenduMedical");
        System.out.println("9- FactureMedicale");
        System.out.println("10- Paiement");
        System.out.println("=========================================");

    }
}
