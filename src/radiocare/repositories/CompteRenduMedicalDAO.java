package radiocare.repositories;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.json.JSONArray;
import org.json.JSONException;

import radiocare.entities.CompteRenduMedical;

public class CompteRenduMedicalDAO {
    private Path fichier;
    private List<CompteRenduMedical> CompteRenduMedicals = new ArrayList<>();

    public void ajouterCompteRenduMedical(CompteRenduMedical CompteRenduMedical) throws JSONException{
        CompteRenduMedicals.add(CompteRenduMedical);
        sauvegarder();
    }
    public CompteRenduMedicalDAO(String FilePath) throws JSONException {
        this.fichier = Path.of(FilePath);
        charger();
        System.out.println("Fichier de donnees: " + fichier.toAbsolutePath());
    }
    public CompteRenduMedical rechercherCompteRenduMedical(String Id_crm) {
        return trouverParId(Id_crm).orElse(null);
    }
    public void modifierCompteRenduMedical(CompteRenduMedical CompteRenduMedical) throws JSONException {
        for (int i=0; i<CompteRenduMedicals.size(); i++) {
            if (CompteRenduMedicals.get(i).getId_crm().equals(CompteRenduMedical.getId_crm())) CompteRenduMedicals.set(i, CompteRenduMedical); 
        }
        sauvegarder();
    }

    public List<CompteRenduMedical> tous() {
        return new ArrayList<>(CompteRenduMedicals);
    }

    public void supprimerCompteRenduMedical(String Id_crm) throws JSONException {
        CompteRenduMedicals.removeIf(p -> p.getId_crm().equals(Id_crm));
        sauvegarder();
    }
    private void charger() throws JSONException{
        CompteRenduMedicals.clear();
        try {
            if (!Files.exists(fichier)) return;
            String contenu = Files.readString(fichier).trim();
            if (contenu.isEmpty()) return;

            JSONArray array = new JSONArray(contenu);
            for (int i = 0; i < array.length(); i++) {
                CompteRenduMedicals.add(CompteRenduMedical.fromJson(array.getJSONObject(i)));
            }
        } catch (IOException e) {
            System.err.println("Read error: " + e.getMessage());
        }
    }

    private void sauvegarder() throws JSONException {
        JSONArray array = new JSONArray();
        for (CompteRenduMedical p : CompteRenduMedicals) {
            array.put(p.toJson());
        }
        try {
            Files.writeString(fichier, array.toString(2));
        } catch (IOException e) {
            System.err.println("Write error: " + e.getMessage());
        }
    }
    public Optional<CompteRenduMedical> trouverParId(String Id_crm) {
    return CompteRenduMedicals.stream()
            .filter(p -> p.getId_crm().equals(Id_crm))
            .findFirst();
}
}
