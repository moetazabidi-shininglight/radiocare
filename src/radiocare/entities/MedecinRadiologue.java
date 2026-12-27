package radiocare.entities;

import java.time.LocalDate;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class MedecinRadiologue {
    private String id_medecin;
    private String cin;
    private String nom;
    private String prenom;
    private String spec; //neuro, osteo, thorac
    private double TrafiPourcentageActe;
    private final List<String> DispoPlanning;

    public MedecinRadiologue(String id_medecin, String cin, String nom, String prenom, String spec, double TrafiPourcentageActe, List<String> DispoPlanning) {
        this.id_medecin = id_medecin;
        this.cin = cin;
        this.nom = nom;
        this.prenom = prenom;
        this.spec = spec;
        this.TrafiPourcentageActe = TrafiPourcentageActe;
        this.DispoPlanning = DispoPlanning;
    }

    public MedecinRadiologue() {
        this.DispoPlanning = null;
    }


    public String getId_medecin() {
        return this.id_medecin;
    }

    public void setId_medecin(String id_medecin) {
        this.id_medecin = id_medecin;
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

    public String getSpec() {
        return this.spec;
    }

    public void setSpec(String spec) {
        this.spec = spec;
    }

    public double getTrafiPourcentageActe() {
        return this.TrafiPourcentageActe;
    }

    public void setTrafiPourcentageActe(double TrafiPourcentageActe) {
        this.TrafiPourcentageActe = TrafiPourcentageActe;
    }

    public List<String> getDispoPlanning() {
        return this.DispoPlanning;
    }

    public JSONObject toJson() throws JSONException {
        JSONObject o = new JSONObject();
        o.put("id_medecin", id_medecin);
        o.put("cin", cin);
        o.put("nom", nom);
        o.put("prenom", prenom);
        o.put("spec", spec);
        o.put("trafipourcentageacte",TrafiPourcentageActe);
        JSONArray d = new JSONArray();
        for (String id : DispoPlanning) {
            d.put(id);
        }
        o.put("dispoplanning", DispoPlanning);
        return o;
    }

    public static MedecinRadiologue fromJson(JSONObject o) throws JSONException {
        MedecinRadiologue m = new MedecinRadiologue();
        m.setId_medecin(o.getString("id_medecin"));
        m.setCin(o.optString("cin"));
        m.setNom(o.optString("nom"));
        m.setPrenom(o.optString("prenom"));
        m.setSpec(o.optString("spec"));
        m.setTrafiPourcentageActe(o.optDouble("trafiporcentageacte"));
        JSONArray d = o.optJSONArray("dispoplanning");
        if (d != null) {
            for (int i = 0; i < d.length(); i++) {
                m.DispoPlanning.add(d.getString(i));
            }
        }
        return m;
    }

}
