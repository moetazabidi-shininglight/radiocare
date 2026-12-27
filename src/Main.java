import java.util.Scanner;

import org.json.JSONException;
import radiocare.controllers.*;
import radiocare.presentation.*;
import radiocare.repositories.*;
import radiocare.services.*;

public class Main {
    public static void main(String[] args) throws JSONException, InvalidChoiceException{
        
        // gestion des examens
        ExamenMedicalDAO examDAO = new ExamenMedicalDAO("src/resources/examenmedical.json");
        ExamenMedicalServices es = new ExamenMedicalServices(examDAO);
        ExamenMedicalUI eui = new ExamenMedicalUI();
        ExamenMedicalController e = new ExamenMedicalController(eui, es);
        
        // gestion des patients
        PatientDAO dao = new PatientDAO("src/resources/patients.json");
        PatientService ps = new PatientService(dao, examDAO);
        PatientUI pui = new PatientUI();
        PatientController p = new PatientController(pui, ps);

        Scanner sc = new Scanner(System.in);
        System.out.println("*************** RADIOCARE ***************");
        System.out.println("===================MENU==================");
        System.out.println("1- Patient ");
        System.out.println("2- MedecinRadiologue X");
        System.out.println("3- ManipulateurRadio X");
        System.out.println("4- EquipementImagerie X");
        System.out.println("5- SalleRadiologie X");
        System.out.println("6- ExamenMedical");
        System.out.println("7- RendezVous");
        System.out.println("8- CompteRenduMedical");
        System.out.println("9- FactureMedicale");
        System.out.println("10- Paiement");
        System.out.println("=========================================");
        int chx_a = sc.nextInt();
        if (chx_a<1 && chx_a>10) throw new InvalidChoiceException("ayo!");
        else {
            if (chx_a==1) {
                System.out.println("********** GESTION DES PATIENTS *********");
                System.out.println("=================OPTIONS=================");
                System.out.println("1> Ajouter");
                System.out.println("2> Editer");
                System.out.println("3> Retirer");
                System.out.println("4> Proprietes");
                System.out.println("5> Enregistrer un Paiement");
                System.out.println("6> Facutrer un examen medical");
                System.out.println("=========================================");
                int chx_b = sc.nextInt();
                if (chx_b==1) p.init();
                else if (chx_b==2) p.editer();
                else if (chx_b==3) p.retirer();
                else if (chx_b==4) p.proprietes();
                else if (chx_b==5) p.paiement(0.0);
                else if (chx_b==6) p.examen(null);
                else throw new InvalidChoiceException("ayyyy!");
            } 
            if (chx_a==6) {
                System.out.println("*********** GESTION DES EXAMENS *********");
                System.out.println("=================OPTIONS=================");
                System.out.println("1> Ajouter");
                System.out.println("2> Editer");
                System.out.println("3> Retirer");
                System.out.println("4> Proprietes");
                System.out.println("=========================================");
                int chx_b = sc.nextInt();
                if (chx_b==1) e.init();
                else if (chx_b==2) e.editer();
                else if (chx_b==3) e.retirer();
                else if (chx_b==4) e.proprietes();
                else throw new InvalidChoiceException("ayyyy!");
            }

        }
    }
}
