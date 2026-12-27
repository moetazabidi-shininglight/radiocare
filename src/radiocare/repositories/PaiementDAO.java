package radiocare.repositories;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.json.JSONArray;
import org.json.JSONException;

import radiocare.entities.Paiement;

public class PaiementDAO {
    private Path fichier;
    private List<Paiement> Paiements = new ArrayList<>();

    public void ajouterPaiement(Paiement Paiement) throws JSONException{
        Paiements.add(Paiement);
        sauvegarder();
    }
    public PaiementDAO(String FilePath) throws JSONException {
        this.fichier = Path.of(FilePath);
        charger();
        System.out.println("Fichier de donnees: " + fichier.toAbsolutePath());
    }
    public Paiement rechercherPaiement(String Id_rdv) {
        return trouverParId(Id_rdv).orElse(null);
    }
    public void modifierPaiement(Paiement Paiement) throws JSONException {
        for (int i=0; i<Paiements.size(); i++) {
            if (Paiements.get(i).getId().equals(Paiement.getId())) Paiements.set(i, Paiement); 
        }
        sauvegarder();
    }

    public List<Paiement> tous() {
        return new ArrayList<>(Paiements);
    }

    public void supprimerPaiement(String Id_rdv) throws JSONException {
        Paiements.removeIf(p -> p.getId().equals(Id_rdv));
        sauvegarder();
    }
    private void charger() throws JSONException{
        Paiements.clear();
        try {
            if (!Files.exists(fichier)) return;
            String contenu = Files.readString(fichier).trim();
            if (contenu.isEmpty()) return;

            JSONArray array = new JSONArray(contenu);
            for (int i = 0; i < array.length(); i++) {
                Paiements.add(Paiement.fromJson(array.getJSONObject(i)));
            }
        } catch (IOException e) {
            System.err.println("Read error: " + e.getMessage());
        }
    }

    private void sauvegarder() throws JSONException {
        JSONArray array = new JSONArray();
        for (Paiement p : Paiements) {
            array.put(p.toJson());
        }
        try {
            Files.writeString(fichier, array.toString(2));
        } catch (IOException e) {
            System.err.println("Write error: " + e.getMessage());
        }
    }
    public Optional<Paiement> trouverParId(String Id_rdv) {
    return Paiements.stream()
            .filter(p -> p.getId().equals(Id_rdv))
            .findFirst();
}
}
