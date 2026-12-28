package radiocare.presentation;

import java.time.LocalDate;
import java.util.Scanner;

import radiocare.entities.CompteRenduMedical;

public class CompteRenduMedicalUI {

    public static CompteRenduMedical saisirCompteRenduMedical() {
        System.out.println("========Saisie du nouveau compte rendu medical========");
        Scanner sc = new Scanner(System.in);

        System.out.println("ID:");
        String id = sc.nextLine();
        
        System.out.println("ID du DRV:");
        String id_rdv = sc.nextLine(); 

        System.out.println("Date:");
        System.out.println("Jour:");
        int jour = sc.nextInt();
        sc.nextLine();

        System.out.println("Mois:");
        int mois = sc.nextInt();
        sc.nextLine();

        System.out.println("Annee:");
        int annee = sc.nextInt();
        sc.nextLine();

        LocalDate date = LocalDate.of(annee, mois, jour);

        System.out.println("Reference Ordonnance Textuelle:");
        String rot = sc.nextLine();

        System.out.println("Transcription Diagnostic Textuel:");
        String tdt = sc.nextLine();

        System.out.println("Code Resultat:");
        String code = sc.nextLine();

        sc.close();
        CompteRenduMedical c = new CompteRenduMedical(id, id_rdv, date, rot, tdt, code);
        System.out.println("=========================================");
        return c;
    }

    public static String retirerCompteRenduMedical() {
        System.out.println("============Retirer un compte rendu medical===========");
        Scanner sc = new Scanner(System.in);

        System.out.println("ID:");
        String num = sc.nextLine();
        sc.close();
        
        return num;
    }

    public static String editerCompteRenduMedical() {
        System.out.println("============Editer un compte rendu medical============");
        Scanner sc = new Scanner(System.in);

        System.out.println("ID:");
        String num = sc.nextLine();
        sc.close();
        
        return num;
    }

    public static String afficherCompteRenduMedical() {
        System.out.println("============Afficher un compte rendu medical============");
        Scanner sc = new Scanner(System.in);

        System.out.println("ID:");
        String id = sc.nextLine();
        sc.close();
        
        return id;
    }

    public static void CompteRenduMedicalProprietes(CompteRenduMedical p) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'CompteRenduMedicalProprietes'");
    }

}
