package radiocare.entities;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class Patient {
    private String cin;
    private String nom;
    private String prenom;
    private LocalDate DateNaissance;
    private String Telephone;
    private String Email;
    private String NumAssurance;
    private double SoldeCompte;
    private List<String> historiqueExamensIds;

    public Patient() {
        this.historiqueExamensIds = new ArrayList<String>();
    }

    public Patient(String cin, String nom, String prenom, LocalDate DateNaissance, String Telephone, String Email, String NumAssurance, double SoldeCompte, String[] HistoriqueExamenIDs) {
        this.cin = cin;
        this.nom = nom;
        this.prenom = prenom;
        this.DateNaissance = DateNaissance;
        this.Telephone = Telephone;
        this.Email = Email;
        this.NumAssurance = NumAssurance;
        this.SoldeCompte = SoldeCompte;
        this.historiqueExamensIds = new ArrayList<String>();
        if (HistoriqueExamenIDs != null) {
            for (String id : HistoriqueExamenIDs) {
                this.historiqueExamensIds.add(id);
            }
        }
    }

    public String getCin() {
        return this.cin;
    }

    public void setCin(String cin) {
        this.cin = cin;
    }

    public String getNom() {
        return this.nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return this.prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public LocalDate getDateNaissance() {
        return this.DateNaissance;
    }

    public void setDateNaissance(LocalDate DateNaissance) {
        this.DateNaissance = DateNaissance;
    }

    public String getTelephone() {
        return this.Telephone;
    }

    public void setTelephone(String Telephone) {
        this.Telephone = Telephone;
    }

    public String getEmail() {
        return this.Email;
    }

    public void setEmail(String Email) {
        this.Email = Email;
    }

    public String getNumAssurance() {
        return this.NumAssurance;
    }

    public void setNumAssurance(String NumAssurance) {
        this.NumAssurance = NumAssurance;
    }

    public double getSoldeCompte() {
        return this.SoldeCompte;
    }

    public void setSoldeCompte(double SoldeCompte) {
        this.SoldeCompte = SoldeCompte;
    }

    public void debiter(double montant) {
        if (SoldeCompte - montant > 0) {
            SoldeCompte-=montant;
        }
    }

    public void crediter(double solde) {
        if (SoldeCompte + solde > 0) {
            SoldeCompte+=solde;
        }
    }

    public void setHistoriqueExamenID(List<String> examen_ids) {
        this.historiqueExamensIds = new ArrayList<String>();
        for (String id : examen_ids) {
            this.historiqueExamensIds.add(id);
        }
    }
    public List<String> getHistoriqueExamensIds() {
        return this.historiqueExamensIds;
    }
    
    // The keys below are the single source of truth: toJson writes them,
    // fromJson reads them. Keep both methods in sync.
    public JSONObject toJson() throws JSONException {
        JSONObject o = new JSONObject();
        o.put("cin", cin);
        o.put("nom", nom);
        o.put("prenom", prenom);
        o.put("dateNaissance", DateNaissance == null ? "" : DateNaissance.toString()); // ISO: 2000-05-04
        o.put("telephone", Telephone);
        o.put("email", Email);
        o.put("numAssurance", NumAssurance);
        o.put("soldeCompte", SoldeCompte);
        JSONArray examens = new JSONArray();
        for (String id : historiqueExamensIds) {
            examens.put(id);
        }
        o.put("historiqueExamensIds", examens);
        return o;
    }

    public static Patient fromJson(JSONObject o) throws JSONException {
        Patient p = new Patient();
        p.setCin(o.getString("cin"));
        p.setNom(o.getString("nom"));
        p.setPrenom(o.getString("prenom"));
        String date = o.optString("dateNaissance", "");
        p.setDateNaissance(date.isEmpty() ? null : LocalDate.parse(date));
        p.setTelephone(o.optString("telephone", ""));
        p.setEmail(o.optString("email", ""));
        p.setNumAssurance(o.optString("numAssurance", ""));
        p.setSoldeCompte(o.optDouble("soldeCompte", 0.0));
        JSONArray examens = o.optJSONArray("historiqueExamensIds");
        if (examens != null) {
            for (int i = 0; i < examens.length(); i++) {
                p.historiqueExamensIds.add(examens.getString(i));
            }
        }
        return p;
    }

    public void AjouterExamenID(String id) {
        historiqueExamensIds.add(id);
    }
}
