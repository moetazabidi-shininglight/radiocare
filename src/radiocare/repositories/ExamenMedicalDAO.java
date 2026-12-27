package radiocare.repositories;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.json.JSONArray;
import org.json.JSONException;

import radiocare.entities.ExamenMedical;

public class ExamenMedicalDAO {
    private Path fichier;
    private List<ExamenMedical> ExamenMedicals = new ArrayList<>();

    public void ajouterExamenMedical(ExamenMedical examen) throws JSONException{
        ExamenMedicals.add(examen);
        examen.changerTarif(0);
        sauvegarder();
    }
    public ExamenMedicalDAO(String FilePath) throws JSONException {
        this.fichier = Path.of(FilePath);
        charger();
        System.out.println("Fichier de donnees: " + fichier.toAbsolutePath());
    }
    public ExamenMedical rechercherExamenMedical(String cin) {
        return trouverParId(cin).orElse(null);
    }
    public void modifierExamenMedical(ExamenMedical ExamenMedical) throws JSONException {
        for (int i=0; i<ExamenMedicals.size(); i++) {
            if (ExamenMedicals.get(i).getId_exam().equals(ExamenMedical.getId_exam())) ExamenMedicals.set(i, ExamenMedical); 
        }
        sauvegarder();
    }

    public void supprimerExamenMedical(String cin) throws JSONException {
        ExamenMedicals.removeIf(p -> p.getId_exam().equals(cin));
        sauvegarder();
    }
    private void charger() throws JSONException{
        ExamenMedicals.clear();
        try {
            if (!Files.exists(fichier)) return;
            String contenu = Files.readString(fichier).trim();
            if (contenu.isEmpty()) return;

            JSONArray array = new JSONArray(contenu);
            for (int i = 0; i < array.length(); i++) {
                ExamenMedicals.add(ExamenMedical.fromJson(array.getJSONObject(i)));
            }
        } catch (IOException e) {
            System.err.println("Read error: " + e.getMessage());
        }
    }

    private void sauvegarder() throws JSONException {
        JSONArray array = new JSONArray();
        for (ExamenMedical p : ExamenMedicals) {
            array.put(p.toJson());
        }
        try {
            Files.writeString(fichier, array.toString(2));
        } catch (IOException e) {
            System.err.println("Write error: " + e.getMessage());
        }
    }

    public Optional<ExamenMedical> trouverParId(String id) {
    return ExamenMedicals.stream()
            .filter(p -> p.getId_exam().equals(id))
            .findFirst();
    }
}
