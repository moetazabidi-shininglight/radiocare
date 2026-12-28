package radiocare.presentation;

import java.time.LocalDate;
import java.util.Scanner;

import radiocare.entities.RendezVous;

public class RendezVousUI {

    public static RendezVous saisirRendezVous() {
        System.out.println("========Saisie du nouveau rendez vous========");
        Scanner sc = new Scanner(System.in);

        System.out.println("ID:");
        String id_rdv = sc.nextLine();
        
        System.out.println("Heure de debut:");
        int heure_deb = sc.nextInt(); 
        sc.nextLine();

        System.out.println("Duree en minutes:");
        int duree = sc.nextInt();
        sc.nextLine(); 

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

        System.out.println("ID medecin:");
        String id_med = sc.nextLine();

        System.out.println("ID patient:");
        String id_pat = sc.nextLine(); 

        System.out.println("ID salle:");
        String id_salle = sc.nextLine();

        System.out.println("ID examen:");
        String id_exam = sc.nextLine();

        System.out.println("Statut: (1-Planifié, 2-En Cours, 3-Réalisé, 4-Annulé) ");
        String statut = sc.nextLine();

        sc.close();
        RendezVous r = new RendezVous(id_rdv, date, heure_deb, duree, id_pat, id_med, id_med, id_salle, id_exam, statut);
        System.out.println("=========================================");
        return r;
    }

    public static String retirerRendezVous() {
        System.out.println("============Retirer un rendez vous===========");
        Scanner sc = new Scanner(System.in);

        System.out.println("ID:");
        String id = sc.nextLine();
        sc.close();
        
        return id;
    }

    public static String editerRendezVous() {
        System.out.println("============Editer un rendez vous============");
        Scanner sc = new Scanner(System.in);

        System.out.println("ID:");
        String id = sc.nextLine();
        sc.close();
        
        return id;
    }

    public static String afficherRendezVous() {
        System.out.println("============Afficher un rendez vous============");
        Scanner sc = new Scanner(System.in);

        System.out.println("ID:");
        String id = sc.nextLine();
        sc.close();
        
        return id;
    }

    public static void RendezVousProprietes(RendezVous p) {
        System.out.println("==========Proprietes du RendezVous==========");
        System.out.println("> ID: "+p.getId_rdv());
        System.out.println("> Date: "+p.getDate());
        System.out.println("> Heure Debut: "+p.getHeureDebut());
        System.out.println("> Duree en minutes: "+p.getDureeMin());
        System.out.println("> ID patient: "+p.getId_patient());
        System.out.println("> ID medecin: "+p.getId_medecin());
        System.out.println("> ID salle: "+p.getId_salle());
        System.out.println("> ID maipulateur: "+p.getId_manip());
        System.out.println("> ID examen: "+p.getId_examen());
        System.out.println("> Statut: "+p.getStatut());
    }
}
