package radiocare.repositories;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.json.JSONArray;
import org.json.JSONException;

import radiocare.entities.FactureMedicale;

public class FactureMedicaleDAO {
    private Path fichier;
    private static List<FactureMedicale> FactureMedicales = new ArrayList<>();

    public void ajouterFactureMedicale(FactureMedicale FactureMedicale) throws JSONException{
        FactureMedicales.add(FactureMedicale);
        sauvegarder();
    }

    public List<FactureMedicale> tous() {
        return new ArrayList<>(FactureMedicales);
    }

    public FactureMedicaleDAO(String FilePath) throws JSONException {
        this.fichier = Path.of(FilePath);
        charger();
        System.out.println("Fichier de donnees: " + fichier.toAbsolutePath());
    }
    public FactureMedicale rechercherFactureMedicale(String Num) {
        return trouverParId(Num).orElse(null);
    }
    public void modifierFactureMedicale(FactureMedicale FactureMedicale) throws JSONException {
        for (int i=0; i<FactureMedicales.size(); i++) {
            if (FactureMedicales.get(i).getNum().equals(FactureMedicale.getNum())) FactureMedicales.set(i, FactureMedicale); 
        }
        sauvegarder();
    }

    public void supprimerFactureMedicale(String Num) throws JSONException {
        FactureMedicales.removeIf(p -> p.getNum().equals(Num));
        sauvegarder();
    }
    private void charger() throws JSONException{
        FactureMedicales.clear();
        try {
            if (!Files.exists(fichier)) return;
            String contenu = Files.readString(fichier).trim();
            if (contenu.isEmpty()) return;

            JSONArray array = new JSONArray(contenu);
            for (int i = 0; i < array.length(); i++) {
                FactureMedicales.add(FactureMedicale.fromJson(array.getJSONObject(i)));
            }
        } catch (IOException e) {
            System.err.println("Read error: " + e.getMessage());
        }
    }

    private void sauvegarder() throws JSONException {
        JSONArray array = new JSONArray();
        for (FactureMedicale p : FactureMedicales) {
            array.put(p.toJson());
        }
        try {
            Files.writeString(fichier, array.toString(2));
        } catch (IOException e) {
            System.err.println("Write error: " + e.getMessage());
        }
    }
    public static Optional<FactureMedicale> trouverParId(String Num) {
    try {
        return FactureMedicales.stream()
                .filter(p -> p.getNum().equals(Num))
                .findFirst();
    } catch (Exception e) {
        e.printStackTrace();
    }
    return null;
}
}
