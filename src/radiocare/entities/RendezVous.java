package radiocare.entities;

import java.time.LocalDate;
import org.json.JSONException;
import org.json.JSONObject;

public class RendezVous {
    private String id_rdv;
    private LocalDate Date;
    private int heureDebut;
    private int DureeMin;
    private String id_patient;
    private String id_medecin;
    private String id_manip;
    private String id_salle;
    private String id_examen;
    private String statut;

    public RendezVous(String id_rdv, LocalDate Date, int heureDebut, int DureeMin, String id_patient, String id_medecin, String id_manip, String id_salle, String id_examen, String statut) {
        this.id_rdv = id_rdv;
        this.Date = Date;
        this.heureDebut = heureDebut;
        this.DureeMin = DureeMin;
        this.id_patient = id_patient;
        this.id_medecin = id_medecin;
        this.id_manip = id_manip;
        this.id_salle = id_salle;
        this.id_examen = id_examen;
        this.statut = statut;
    }

    public RendezVous() {
    }

    public String getId_rdv() {
        return this.id_rdv;
    }

    public void setId_rdv(String id_rdv) {
        this.id_rdv = id_rdv;
    }

    public LocalDate getDate() {
        return this.Date;
    }

    public void setDate(LocalDate Date) {
        this.Date = Date;
    }

    public int getHeureDebut() {
        return this.heureDebut;
    }

    public void setHeureDebut(int heureDebut) {
        this.heureDebut = heureDebut;
    }

    public int getDureeMin() {
        return this.DureeMin;
    }

    public void setDureeMin(int DureeMin) {
        this.DureeMin = DureeMin;
    }

    public String getId_patient() {
        return this.id_patient;
    }

    public void setId_patient(String id_patient) {
        this.id_patient = id_patient;
    }

    public String getId_medecin() {
        return this.id_medecin;
    }

    public void setId_medecin(String id_medecin) {
        this.id_medecin = id_medecin;
    }

    public String getId_manip() {
        return this.id_manip;
    }

    public void setId_manip(String id_manip) {
        this.id_manip = id_manip;
    }

    public String getId_salle() {
        return this.id_salle;
    }

    public void setId_salle(String id_salle) {
        this.id_salle = id_salle;
    }

    public String getId_examen() {
        return this.id_examen;
    }

    public void setId_examen(String id_examen) {
        this.id_examen = id_examen;
    }

    public String getStatut() {
        return this.statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public boolean chevauche(RendezVous r) {
        if (!this.Date.equals(r.getDate())) return false;
        int debut1 = this.heureDebut;       
        int fin1 = this.heureDebut + this.DureeMin;
        int debut2 = r.getHeureDebut(),  fin2 = r.getHeureDebut() + r.getDureeMin();
        return debut1 < fin2 && debut2 < fin1;
    }    

    public JSONObject toJson() throws JSONException {
        JSONObject o = new JSONObject();
        o.put("id_rdv", id_rdv);
        o.put("date", Date == null ? "" : Date.toString());
        o.put("heure_deb", heureDebut);
        o.put("id_patient", id_patient);
        o.put("id_medecin", id_medecin);
        o.put("id_manip", id_manip);
        o.put("id_salle", id_salle);
        o.put("id_exam", id_examen);
        o.put("statut", statut);
        return o;
    }

    public static RendezVous fromJson(JSONObject o) throws JSONException {
        RendezVous r = new RendezVous();
        r.setId_rdv(o.getString("id_rdv"));
        String date = o.optString("date", "");
        r.setDate(date.isEmpty() ? null : LocalDate.parse(date));
        r.setHeureDebut(o.optInt("heure_deb"));
        r.setId_patient(o.optString("id_patient", ""));
        r.setId_medecin(o.optString("id_medecin", ""));
        r.setId_salle(o.optString("id_salle", ""));
        r.setId_examen(o.getString("id_exam"));
        r.setStatut(o.getString("statut"));
        return r;
    }
    
}
