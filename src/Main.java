import com.nicoselomin.Bibliotheque;
import com.nicoselomin.Livre;

import java.util.Scanner;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Bibliotheque biblio = new Bibliotheque();
        Scanner sc = new Scanner(System.in);
        int choix;
        do {
            System.out.println("\n=== MENU BIBLIOTHEQUE ===");
            System.out.println("1. Ajouter un livre");
            System.out.println("2. Afficher les livres");
            System.out.println("3. Sauvegarder");
            System.out.println("4. Charger");
            System.out.println("0. Quitter");
            System.out.print("Votre choix : ");
            choix = sc.nextInt();
            sc.nextLine(); // vider le buffer
            switch (choix) {
                case 1:
                    System.out.print("Titre : ");
                    String titre = sc.nextLine();
                    System.out.print("Auteur : ");
                    String auteur = sc.nextLine();
                    System.out.print("Année : ");
                    int annee = sc.nextInt();
                    sc.nextLine();
                    biblio.ajouterLivre(new Livre(titre, auteur, annee));
                    break;
                case 2:
                    biblio.afficherLivres();
                    break;
                case 3:
                    biblio.sauvegarder("bibliotheque.txt");
                    break;
                case 4:
                    biblio.charger("bibliotheque.txt");
                    break;
                case 0:
                    System.out.println("Au revoir !");
                    break;
                default:
                    System.out.println("Choix invalide.");
            }
        } while (choix != 0);

        sc.close();
    }
}
