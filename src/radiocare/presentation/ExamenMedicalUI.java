package radiocare.presentation;

import java.util.Scanner;

import radiocare.entities.ExamenMedical;

public class ExamenMedicalUI {
    public static ExamenMedical saisirExamenMedical() {
        System.out.println("========Saisie du nouveau examen medical========");
        Scanner sc = new Scanner(System.in);

        System.out.println("ID:");
        String id = sc.nextLine();

        

        System.out.println("Code Acte:");
        String code = sc.nextLine();

        System.out.println("Libelle (1-IRM Cérébrale, 2-Scanner, 3-Thoracique, 4-Écho Abdominale, 5-RX Poumon");
        String lib = sc.nextLine();

        System.out.println("Duree estimee en minutes:");
        int duree = sc.nextInt();
        sc.nextLine();

        System.out.println("Tarif hors taxe:");
        double tarif = sc.nextDouble();
        sc.nextLine();
        
        sc.close();
        ExamenMedical e = new ExamenMedical(id, code, lib, duree, tarif);
        System.out.println("=========================================");
        return e;
    }
    public static void ExamenMedicalProprietes(ExamenMedical m) {
        System.out.println("==========Proprietes d'examen medical==========");
        System.out.println("> ID: "+m.getId_exam());
        System.out.println("> Code acte: "+m.getCodeActe());
        System.out.println("> Libelle: "+m.getLibelle());
        System.out.println("> Duree estimee en minutes: "+m.getDureeEstimeMinutes());
        System.out.println("> Tarif hors taxe: "+m.getTarifHT());
    }

    public static String retirerExamenMedical() {
        System.out.println("============Retirer un examen medical===========");
        Scanner sc = new Scanner(System.in);

        System.out.println("ID:");
        String id = sc.nextLine();
        sc.close();
        
        return id;
    }

    public static String editerExamenMedical() {
        System.out.println("============Editer un examen medical============");
        Scanner sc = new Scanner(System.in);

        System.out.println("ID:");
        String id = sc.nextLine();
        sc.close();
        
        return id;
    }

    public static String afficherExamenMedical() {
        System.out.println("============Afficher un examen medical============");
        Scanner sc = new Scanner(System.in);

        System.out.println("ID:");
        String id = sc.nextLine();
        sc.close();
        
        return id;
    }
}
