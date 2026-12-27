package radiocare.entities;

import java.time.LocalDate;

import org.json.JSONException;
import org.json.JSONObject;

public class Paiement {
    private String id;
    private String NumFacture;
    private LocalDate date;
    private double MontantReçu;
    private String mode;

    public Paiement() {
    }

    public Paiement(String id, String NumFacture, LocalDate date, double MontantReçu, String mode) {
        this.id = id;
        this.NumFacture = NumFacture;
        this.date = date;
        this.MontantReçu = MontantReçu;
        this.mode = mode;
    }

    public String getId() {
        return this.id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNumFacture() {
        return this.NumFacture;
    }

    public void setNumFacture(String NumFacture) {
        this.NumFacture = NumFacture;
    }

    public LocalDate getDate() {
        return this.date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public double getMontantReçu() {
        return this.MontantReçu;
    }

    public void setMontantReçu(double MontantReçu) {
        this.MontantReçu = MontantReçu;
    }

    public String getMode() {
        return this.mode;
    }

    public void setMode(String mode) {
        this.mode = mode;
    }

    public JSONObject toJson() throws JSONException {
        JSONObject o = new JSONObject();
        o.put("id", id);
        o.put("numfacture", NumFacture);
        o.put("date", date == null ? "" : date.toString());
        o.put("montantreçu", MontantReçu);
        o.put("modepaiement", mode);
        return o;
    }

    public static Paiement fromJson(JSONObject o) throws JSONException {
        Paiement p = new Paiement();
        p.setId(o.getString("id"));
        p.setNumFacture(o.optString("numfacture"));
        String date = o.optString("date", "");
        p.setDate(date.isEmpty() ? null : LocalDate.parse(date));
        p.setMontantReçu(o.optDouble("montantreçu"));
        p.setMode(o.getString("modepaiement"));
        return p;
    }
}
