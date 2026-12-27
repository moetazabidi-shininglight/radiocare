package radiocare.presentation;

import java.time.LocalDate;
import java.util.Scanner;

import radiocare.entities.Paiement;

public class PaiementUI {

    public static Paiement saisirPaiement() {
        System.out.println("========Saisie du nouveau paiement========");
        Scanner sc = new Scanner(System.in);

        System.out.println("ID:");
        String id = sc.nextLine();
        
        System.out.println("N° Facture:");
        String nom = sc.nextLine(); 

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

        System.out.println("Montant reçu:");
        double montant = sc.nextDouble();
        sc.nextLine();

        System.out.println("Mode paiement:");
        String mode = sc.nextLine(); 

        sc.close();
        Paiement p = new Paiement(id, nom, date, montant, mode);
        System.out.println("=========================================");
        return p;
    }
    public static String retirerPaiement() {
        System.out.println("============Retirer un paiement===========");
        Scanner sc = new Scanner(System.in);

        System.out.println("ID:");
        String id = sc.nextLine();
        sc.close();
        
        return id;
    }
    public static String editerPaiement() {
        System.out.println("============Editer un paiement============");
        Scanner sc = new Scanner(System.in);

        System.out.println("ID:");
        String id = sc.nextLine();
        sc.close();
        
        return id;
    }

}
