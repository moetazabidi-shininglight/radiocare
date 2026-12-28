package radiocare.repositories;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.json.JSONArray;
import org.json.JSONException;

import radiocare.entities.ManipulateurRadio;

public class ManipulateurRadioDAO {
    private Path fichier;
    private static List<ManipulateurRadio> ManipulateurRadios = new ArrayList<>();

    public void ajouterManipulateurRadio(ManipulateurRadio ManipulateurRadio) throws JSONException{
        ManipulateurRadios.add(ManipulateurRadio);
        sauvegarder();
    }

    public List<ManipulateurRadio> tous() {
        return new ArrayList<>(ManipulateurRadios);
    }

    public ManipulateurRadioDAO(String FilePath) throws JSONException {
        this.fichier = Path.of(FilePath);
        charger();
        System.out.println("Fichier de donnees: " + fichier.toAbsolutePath());
    }
    public ManipulateurRadio rechercherManipulateurRadio(String Id_manip) {
        return trouverParId(Id_manip).orElse(null);
    }
    public void modifierManipulateurRadio(ManipulateurRadio ManipulateurRadio) throws JSONException {
        for (int i=0; i<ManipulateurRadios.size(); i++) {
            if (ManipulateurRadios.get(i).getId_manip().equals(ManipulateurRadio.getId_manip())) ManipulateurRadios.set(i, ManipulateurRadio); 
        }
        sauvegarder();
    }

    public void supprimerManipulateurRadio(String Id_manip) throws JSONException {
        ManipulateurRadios.removeIf(p -> p.getId_manip().equals(Id_manip));
        sauvegarder();
    }
    private void charger() throws JSONException{
        ManipulateurRadios.clear();
        try {
            if (!Files.exists(fichier)) return;
            String contenu = Files.readString(fichier).trim();
            if (contenu.isEmpty()) return;

            JSONArray array = new JSONArray(contenu);
            for (int i = 0; i < array.length(); i++) {
                ManipulateurRadios.add(ManipulateurRadio.fromJson(array.getJSONObject(i)));
            }
        } catch (IOException e) {
            System.err.println("Read error: " + e.getMessage());
        }
    }

    private void sauvegarder() throws JSONException {
        JSONArray array = new JSONArray();
        for (ManipulateurRadio p : ManipulateurRadios) {
            array.put(p.toJson());
        }
        try {
            Files.writeString(fichier, array.toString(2));
        } catch (IOException e) {
            System.err.println("Write error: " + e.getMessage());
        }
    }
    public static Optional<ManipulateurRadio> trouverParId(String Id_manip) {
    try {
        return ManipulateurRadios.stream()
                .filter(p -> p.getId_manip().equals(Id_manip))
                .findFirst();
    } catch (Exception e) {
        e.printStackTrace();
    }
    return null;
    }
}
