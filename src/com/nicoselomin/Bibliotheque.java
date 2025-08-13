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

}
