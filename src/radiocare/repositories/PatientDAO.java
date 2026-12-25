package radiocare.repositories;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import radiocare.entities.Patient;

public class PatientDAO {

    private Path fichier;
    private List<Patient> patients = new ArrayList<>();

    public void ajouterPatient(Patient patient) throws JSONException{
        patients.add(patient);
        sauvegarder();
    }
    public PatientDAO(String FilePath) throws JSONException {
        this.fichier = Path.of(FilePath);
        charger();
        System.out.println("Fichier de donnees: " + fichier.toAbsolutePath());
    }
    public Patient rechercherPatient(String cin) {
        return trouverParId(cin).orElse(null);
    }
    public void modifierPatient(Patient patient) throws JSONException {
        for (int i=0; i<patients.size(); i++) {
            if (patients.get(i).getCin().equals(patient.getCin())) patients.set(i, patient); 
        }
        sauvegarder();
    }

    public void supprimerPatient(String cin) throws JSONException {
        patients.removeIf(p -> p.getCin().equals(cin));
        sauvegarder();
    }
    private void charger() throws JSONException{
        patients.clear();
        try {
            if (!Files.exists(fichier)) return;
            String contenu = Files.readString(fichier).trim();
            if (contenu.isEmpty()) return;

            JSONArray array = new JSONArray(contenu);
            for (int i = 0; i < array.length(); i++) {
                patients.add(Patient.fromJson(array.getJSONObject(i)));
            }
        } catch (IOException e) {
            System.err.println("Read error: " + e.getMessage());
        }
    }

    private void sauvegarder() throws JSONException {
        JSONArray array = new JSONArray();
        for (Patient p : patients) {
            array.put(p.toJson());
        }
        try {
            Files.writeString(fichier, array.toString(2));
        } catch (IOException e) {
            System.err.println("Write error: " + e.getMessage());
        }
    }
    public Optional<Patient> trouverParId(String cin) {
    return patients.stream()
            .filter(p -> p.getCin().equals(cin))
            .findFirst();
}
}