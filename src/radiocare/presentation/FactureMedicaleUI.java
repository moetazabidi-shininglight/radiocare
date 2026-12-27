package radiocare.presentation;

import java.util.Scanner;

import radiocare.entities.FactureMedicale;

public class FactureMedicaleUI {

    public static FactureMedicale saisirFactureMedicale() {
        System.out.println("========Saisie du nouveau facture medicale========");
        Scanner sc = new Scanner(System.in);

        System.out.println("Numero:");
        String num = sc.nextLine();
        
        System.out.println("ID du patient:");
        String id_pat = sc.nextLine(); 

        System.out.println("ID du RDV:");
        String id_rdv = sc.nextLine();

        System.out.println("Montant HT:");
        double mHT = sc.nextDouble();
        sc.nextLine();

        System.out.println("Taux TVA:");
        double tva = sc.nextDouble();
        sc.nextLine();

        System.out.println("Montant TTC:");
        double ttc = sc.nextDouble();
        sc.nextLine();

        System.out.println("PartAssurance:");
        String pa = sc.nextLine();

        System.out.println("PartPatient:");
        String pp = sc.nextLine();

        System.out.println("Statut paiement: (1-Réglée, 2-En Attente, 3-Retard) ");
        String statut = sc.nextLine();

        sc.close();
        
        System.out.println("=========================================");
        FactureMedicale f = new FactureMedicale(num, id_pat, id_rdv, mHT, tva, ttc, pa, pp, statut);
        return f;
    }

    public static void FactureMedicaleProprietes(FactureMedicale m) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'FactureMedicaleProprietes'");
    }

    public static String retirerFactureMedicale() {
        System.out.println("============Retirer un facture medicale===========");
        Scanner sc = new Scanner(System.in);

        System.out.println("Numero:");
        String num = sc.nextLine();
        sc.close();
        
        return num;
    }

    public static String editerFactureMedicale() {
        System.out.println("============Editer un facture medicale============");
        Scanner sc = new Scanner(System.in);

        System.out.println("Numero:");
        String num = sc.nextLine();
        sc.close();
        
        return num;
    }

}
