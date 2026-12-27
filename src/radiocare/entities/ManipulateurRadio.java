package radiocare.entities;

import java.time.LocalDate;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class ManipulateurRadio {
    private String id_manip;
    private String cin;
    private String nom;
    private String prenom;
    private String hebiliations; //irm, scanner, rayons x
    private double TarifHoraire;
    private final List<String> StatusDispo;

    public ManipulateurRadio(String id_manip, String cin, String nom, String prenom, String hebiliations, double TarifHoraire, List<String> StatusDispo) {
        this.id_manip = id_manip;
        this.cin = cin;
        this.nom = nom;
        this.prenom = prenom;
        this.hebiliations = hebiliations;
        this.TarifHoraire = TarifHoraire;
        this.StatusDispo = StatusDispo;
    }

    public ManipulateurRadio() {
        this.StatusDispo = null;
    }


    public String getId_manip() {
        return this.id_manip;
    }

    public void setId_manip(String id_manip) {
        this.id_manip = id_manip;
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

    public String getHebiliations() {
        return this.hebiliations;
    }

    public void setHebiliations(String hebiliations) {
        this.hebiliations = hebiliations;
    }

    public double getTarifHoraire() {
        return this.TarifHoraire;
    }

    public void setTarifHoraire(double TarifHoraire) {
        this.TarifHoraire = TarifHoraire;
    }

    public List<String> getStatusDispo() {
        return this.StatusDispo;
    }

    public JSONObject toJson() throws JSONException {
        JSONObject o = new JSONObject();
        o.put("id_manip", id_manip);
        o.put("cin", cin);
        o.put("nom", nom);
        o.put("prenom", prenom);
        o.put("hebiliations", hebiliations);
        o.put("tarifhoraire", TarifHoraire);
        JSONArray d = new JSONArray();
        for (String id : StatusDispo) {
            d.put(id);
        }
        o.put("statusdispo", StatusDispo);
        return o;
    }

    public static ManipulateurRadio fromJson(JSONObject o) throws JSONException {
        ManipulateurRadio p = new ManipulateurRadio();
        p.setId_manip(o.getString("id_manip"));
        p.setCin(o.optString("cin"));
        p.setNom(o.optString("nom"));
        p.setPrenom(o.optString("prenom"));
        p.setHebiliations(o.optString("hebiliation"));
        p.setTarifHoraire(o.getDouble("tarifhoraire"));
        JSONArray d = o.optJSONArray("statusdispo");
        if (d != null) {
            for (int i = 0; i < d.length(); i++) {
                p.StatusDispo.add(d.getString(i));
            }
        }
        return p;
    }
}
