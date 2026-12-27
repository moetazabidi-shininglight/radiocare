package radiocare.entities;
import java.time.LocalDate;
import java.util.Objects;

import org.json.JSONException;
import org.json.JSONObject;

public class FactureMedicale {
    private String num;
    private String id_patient;
    private String id_rdv;
    private double montantHT;
    private double tauxTVA;
    private double montantTTC;
    private double PartAssurance;
    private double PartPatient;
    private String StatutPaiement;

    public FactureMedicale() {
    }

    public FactureMedicale(String num, String id_patient, String id_rdv, double montantHT, double tauxTVA, double montantTTC, double PartAssurance, double PartPatient, String StatutPaiement) {
        this.num = num;
        this.id_patient = id_patient;
        this.id_rdv = id_rdv;
        this.montantHT = montantHT;
        this.tauxTVA = tauxTVA;
        this.montantTTC = montantTTC;
        this.PartAssurance = PartAssurance;
        this.PartPatient = PartPatient;
        this.StatutPaiement = StatutPaiement;
    }

    public String getNum() {
        return this.num;
    }

    public void setNum(String num) {
        this.num = num;
    }

    public String getId_patient() {
        return this.id_patient;
    }

    public void setId_patient(String id_patient) {
        this.id_patient = id_patient;
    }

    public String getId_rdv() {
        return this.id_rdv;
    }

    public void setId_rdv(String id_rdv) {
        this.id_rdv = id_rdv;
    }

    public double getMontantHT() {
        return this.montantHT;
    }

    public void setMontantHT(double montantHT) {
        this.montantHT = montantHT;
    }

    public double getTauxTVA() {
        return this.tauxTVA;
    }

    public void setTauxTVA(double tauxTVA) {
        this.tauxTVA = tauxTVA;
    }

    public double getMontantTTC() {
        return this.montantTTC;
    }

    public void setMontantTTC(double montantTTC) {
        this.montantTTC = montantTTC;
    }

    public double getPartAssurance() {
        return this.PartAssurance;
    }

    public void setPartAssurance(double PartAssurance) {
        this.PartAssurance = PartAssurance;
    }

    public double getPartPatient() {
        return this.PartPatient;
    }

    public void setPartPatient(double PartPatient) {
        this.PartPatient = PartPatient;
    }

    public String getStatutPaiement() {
        return this.StatutPaiement;
    }

    public void setStatutPaiement(String StatutPaiement) {
        this.StatutPaiement = StatutPaiement;
    }

    private static final double TVA = 0.19;

    public void calculer(double montantHT, double tauxPriseEnChargeAssurance) {
        this.montantHT=montantHT;
        this.montantTTC=montantHT*(1+TVA);
        this.PartAssurance=montantTTC*tauxPriseEnChargeAssurance;
        this.PartPatient=montantTTC-PartAssurance;
        this.StatutPaiement="En Attente";
    }

    public void mettreAJourStatut(double totalRecu, LocalDate aujourdhui, LocalDate echeance) {
        if (totalRecu >= PartPatient)  {     
            StatutPaiement = "Réglée";   
        }
        else if (aujourdhui.isAfter(echeance)) {
                StatutPaiement = "Retard"; 
            }
        else  {                               
            StatutPaiement = "En Attente"; 
        }
    }

    public JSONObject toJson() throws JSONException {
        JSONObject o = new JSONObject();
        o.put("num", num);
        o.put("id_patient", id_patient);
        o.put("id_rdv", id_rdv);
        o.put("montantHT", montantHT);
        o.put("tauxTVA", tauxTVA);
        o.put("montantTTC", montantTTC);
        o.put("PartAssurance", PartAssurance);
        o.put("PartPatient", PartPatient);
        o.put("StatutPaiement", StatutPaiement);
        return o;
    }

    public static FactureMedicale fromJson(JSONObject o) throws JSONException {
        FactureMedicale f = new FactureMedicale();
        f.setNum(o.optString("num",""));
        f.setId_patient(o.optString("id_patient", ""));
        f.setId_rdv(o.optString("id_rdv", ""));
        f.setMontantHT(o.optDouble("montantHT"));
        f.setMontantTTC(o.optDouble("montantTTC"));
        f.setPartAssurance(o.optDouble("PartAssurance"));
        f.setPartPatient(o.optDouble("PartPatient"));
        f.setStatutPaiement(o.optString("StatutPaiement", ""));
        return f;
    }
    
}
