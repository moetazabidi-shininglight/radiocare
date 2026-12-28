package radiocare.repositories;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.json.JSONArray;
import org.json.JSONException;

import radiocare.entities.MedecinRadiologue;

public class MedecinRadiologueDAO {
    private Path fichier;
    private static List<MedecinRadiologue> MedecinRadiologues = new ArrayList<>();

    public void ajouterMedecinRadiologue(MedecinRadiologue MedecinRadiologue) throws JSONException{
        MedecinRadiologues.add(MedecinRadiologue);
        sauvegarder();
    }

    public List<MedecinRadiologue> tous() {
        return new ArrayList<>(MedecinRadiologues);
    }

    public MedecinRadiologueDAO(String FilePath) throws JSONException {
        this.fichier = Path.of(FilePath);
        charger();
        System.out.println("Fichier de donnees: " + fichier.toAbsolutePath());
    }
    public MedecinRadiologue rechercherMedecinRadiologue(String Id_medecin) {
        return trouverParId(Id_medecin).orElse(null);
    }
    public void modifierMedecinRadiologue(MedecinRadiologue MedecinRadiologue) throws JSONException {
        for (int i=0; i<MedecinRadiologues.size(); i++) {
            if (MedecinRadiologues.get(i).getId_medecin().equals(MedecinRadiologue.getId_medecin())) MedecinRadiologues.set(i, MedecinRadiologue); 
        }
        sauvegarder();
    }

    public void supprimerMedecinRadiologue(String Id_medecin) throws JSONException {
        MedecinRadiologues.removeIf(p -> p.getId_medecin().equals(Id_medecin));
        sauvegarder();
    }
    private void charger() throws JSONException{
        MedecinRadiologues.clear();
        try {
            if (!Files.exists(fichier)) return;
            String contenu = Files.readString(fichier).trim();
            if (contenu.isEmpty()) return;

            JSONArray array = new JSONArray(contenu);
            for (int i = 0; i < array.length(); i++) {
                MedecinRadiologues.add(MedecinRadiologue.fromJson(array.getJSONObject(i)));
            }
        } catch (IOException e) {
            System.err.println("Read error: " + e.getMessage());
        }
    }

    private void sauvegarder() throws JSONException {
        JSONArray array = new JSONArray();
        for (MedecinRadiologue p : MedecinRadiologues) {
            array.put(p.toJson());
        }
        try {
            Files.writeString(fichier, array.toString(2));
        } catch (IOException e) {
            System.err.println("Write error: " + e.getMessage());
        }
    }
    public static Optional<MedecinRadiologue> trouverParId(String Id_medecin) {
    try {
        return MedecinRadiologues.stream()
                .filter(p -> p.getId_medecin().equals(Id_medecin))
                .findFirst();
    } catch (Exception e) {
        e.printStackTrace();
    }
    return null;
    }
}
    
