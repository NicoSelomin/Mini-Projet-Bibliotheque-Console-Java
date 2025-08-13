package com.nicoselomin;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Bibliotheque {
    private ArrayList<Livre> livres = new ArrayList<>();

    public void ajouterLivre(Livre livre){
        livres.add(livre);
        System.out.println("Livre ajouté !");
    }

    public void afficherLivres(){
        if (livres.isEmpty()){
            System.out.println("Aucun livre disponible.");
            return;
        }
        for (Livre l : livres){
            System.out.println(l);
        }
    }

    // Sauvegarde dans un fichier
    public void sauvegarder(String nomFichier) {
        try (FileWriter fw = new FileWriter(nomFichier)) {
            for (Livre l : livres) {
                fw.write(l.getTitre() + ";" + l.getAuteur() + ";" + l.getAnnee() + "\n");
            }
            System.out.println("Données sauvegardées !");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Chargement depuis un fichier
    public void charger(String nomFichier) {
        livres.clear();
        try (BufferedReader br = new BufferedReader(new FileReader(nomFichier))) {
            String ligne;
            while ((ligne = br.readLine()) != null) {
                String[] parts = ligne.split(";");
                if (parts.length == 3) {
                    livres.add(new Livre(parts[0], parts[1], Integer.parseInt(parts[2])));
                }
            }
            System.out.println("Données chargées !");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
