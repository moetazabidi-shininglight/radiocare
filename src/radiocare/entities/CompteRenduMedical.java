package radiocare.entities;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;

import org.json.JSONException;
import org.json.JSONObject;

public class CompteRenduMedical {
    private String id_crm;
    private String id_rdv;
    private LocalDate date;
    private String rot;
    private String tdt;
    private String code_res; // (Normal, Anomalie, Urgent)

    public CompteRenduMedical() {
    }

    public CompteRenduMedical(String id_crm, String id_rdv, LocalDate date, String rot, String tdt, String code_res) {
        this.id_crm = id_crm;
        this.id_rdv = id_rdv;
        this.date = date;
        this.rot = rot;
        this.tdt = tdt;
        this.code_res = code_res;
    }

    public String getId_crm() {
        return this.id_crm;
    }

    public void setId_crm(String id_crm) {
        this.id_crm = id_crm;
    }

    public String getId_rdv() {
        return this.id_rdv;
    }

    public void setId_rdv(String id_rdv) {
        this.id_rdv = id_rdv;
    }

    public LocalDate getDate() {
        return this.date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getRot() {
        return this.rot;
    }

    public void setRot(String rot) {
        this.rot = rot;
    }

    public String getTdt() {
        return this.tdt;
    }

    public void setTdt(String tdt) {
        this.tdt = tdt;
    }

    public String getCode_res() {
        return this.code_res;
    }

    public void setCode_res(String code_res) {
        this.code_res = code_res;
    }

    public static final List<String> RESULTATS = List.of("Normal", "Anomalie", "Urgent");

    public void definirResultat(String code) {
        if (!RESULTATS.contains(code)) throw new IllegalArgumentException("Code invalide: " + code);
        this.code_res = code;
    }  

    public JSONObject toJson() throws JSONException {
        JSONObject o = new JSONObject();
        o.put("id_crm", id_crm);
        o.put("id_rdv", id_rdv);
        o.put("date", date);
        o.put("rot", rot);
        o.put("tdt", tdt);
        o.put("code_res", code_res);
        return o;
    }

    public static CompteRenduMedical fromJson(JSONObject o) throws JSONException {
        CompteRenduMedical e = new CompteRenduMedical();
        e.setId_crm(o.getString("id_crm"));
        e.setId_rdv(o.optString("id_rdv"));
        String date = o.optString("date", "");
        e.setDate(date.isEmpty() ? null : LocalDate.parse(date));
        e.setRot(o.optString("rot"));
        e.setTdt(o.optString("tdt"));
        e.setCode_res(o.optString("code_res"));
        return e;
    }
    
}
