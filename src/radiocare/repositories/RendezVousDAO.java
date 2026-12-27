package radiocare.repositories;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.json.JSONArray;
import org.json.JSONException;

import radiocare.entities.RendezVous;

public class RendezVousDAO {
    private Path fichier;
    private List<RendezVous> RendezVouss = new ArrayList<>();

    public void ajouterRendezVous(RendezVous RendezVous) throws JSONException{
        RendezVouss.add(RendezVous);
        sauvegarder();
    }
    public RendezVousDAO(String FilePath) throws JSONException {
        this.fichier = Path.of(FilePath);
        charger();
        System.out.println("Fichier de donnees: " + fichier.toAbsolutePath());
    }
    public RendezVous rechercherRendezVous(String Id_rdv) {
        return trouverParId(Id_rdv).orElse(null);
    }
    public void modifierRendezVous(RendezVous RendezVous) throws JSONException {
        for (int i=0; i<RendezVouss.size(); i++) {
            if (RendezVouss.get(i).getId_rdv().equals(RendezVous.getId_rdv())) RendezVouss.set(i, RendezVous); 
        }
        sauvegarder();
    }

    public void supprimerRendezVous(String Id_rdv) throws JSONException {
        RendezVouss.removeIf(p -> p.getId_rdv().equals(Id_rdv));
        sauvegarder();
    }

    public List<RendezVous> tous() {
        return new ArrayList<>(RendezVouss);
    }

    private void charger() throws JSONException{
        RendezVouss.clear();
        try {
            if (!Files.exists(fichier)) return;
            String contenu = Files.readString(fichier).trim();
            if (contenu.isEmpty()) return;

            JSONArray array = new JSONArray(contenu);
            for (int i = 0; i < array.length(); i++) {
                RendezVouss.add(RendezVous.fromJson(array.getJSONObject(i)));
            }
        } catch (IOException e) {
            System.err.println("Read error: " + e.getMessage());
        }
    }

    private void sauvegarder() throws JSONException {
        JSONArray array = new JSONArray();
        for (RendezVous p : RendezVouss) {
            array.put(p.toJson());
        }
        try {
            Files.writeString(fichier, array.toString(2));
        } catch (IOException e) {
            System.err.println("Write error: " + e.getMessage());
        }
    }
    public Optional<RendezVous> trouverParId(String Id_rdv) {
    return RendezVouss.stream()
            .filter(p -> p.getId_rdv().equals(Id_rdv))
            .findFirst();
    }
}
