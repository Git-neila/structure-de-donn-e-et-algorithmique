import java.util.Random;
import java.util.LinkedList;
import java.util.ListIterator;
import java.util.Scanner;

public class SerpentsEtEchelles {

    public static void main(String[] args) {
       
        // Créer un plateau de jeu
        TableauDeJeu tableau = new TableauDeJeu();

        // Lire le nombre de joueurs depuis l'entrée standard
       /*  Scanner scaner = new Scanner(System.in);
        System.out.print("Entrez le nombre de joueurs (entre 1 et 6) : ");
        int nbJoueurs = scaner.nextInt();
        scaner.nextLine(); // Pour consommer la fin de ligne après avoir lu un entier
       */

        // Lire le nombre de joueurs dans la ligne de commande et les ajouter à la liste chaînée
         if (args.length == 0) {
            System.out.println("Veuillez spécifier le nombre de joueurs en argument.");
            return;
        }
        int nbJoueurs = Integer.parseInt(args[0]);
        
        if (nbJoueurs < 1 || nbJoueurs > 6) {
            throw new RuntimeException("Nombre de joueurs invalide");
        }
        LinkedList<Joueur> joueurs = new LinkedList<>();
        for (int i = 0; i < nbJoueurs; i++) {
            joueurs.add(new Joueur());
        }

        // Initialiser la variable de contrôle pour la boucle du jeu
        boolean finDepartie = false;

        // Sélectionner le joueur courant
        Joueur joueurCourrant = joueurs.getFirst();

        // Boucle principale du jeu
        while (!finDepartie) {
            System.out.println("Tour de " + joueurCourrant.getNom());

            // Lancer le dé et déplacer le joueur courant
            int deplacement = rouleLeDe();
            System.out.println(joueurCourrant.getNom() + " a obtenu " + deplacement);
            int nouvellePosition = joueurCourrant.getPosition() + deplacement;

            // Vérifier si le joueur a atteint ou dépassé la case 99
            if (nouvellePosition >= 99) {
                nouvellePosition = 99;
                finDepartie = true;
            }

            // Mettre à jour la position du joueur courant
            joueurCourrant.setPosition(nouvellePosition);

            // Afficher la nouvelle position du joueur
            System.out.println("Le joueur  " + joueurCourrant.getNom() + " a atteint la tuile " + joueurCourrant.getPosition());

            // Vérifier si la nouvelle position contient un serpent ou une échelle
            Tuile tuileActuelle = tableau.getTableau()[nouvellePosition];
            if (tuileActuelle.isType()) {
                System.out.println(joueurCourrant.getNom() + " a trouvé un serpent ou une échelle.");
                int destination = tuileActuelle.getDestination();
                System.out.println("Le joueur se déplace à la case " + destination);
                joueurCourrant.setPosition(destination);
            }

            // Passer au joueur suivant
            ListIterator<Joueur> iterator = joueurs.listIterator();
            while (iterator.hasNext()) {
                Joueur nextJoueur = iterator.next();
                if (nextJoueur.equals(joueurCourrant)) {
                    if (iterator.hasNext()) {
                        joueurCourrant = iterator.next();
                    } else {
                        joueurCourrant = joueurs.getFirst(); // Retourner au premier joueur si on est à la fin de la liste
                    }
                    break;
                }
            }
        }
        System.out.println("Le joueur " + joueurCourrant.getNom() + " a gagné");
    }

    // Retourne un nombre entre 1 et 6 (inclus) de manière équiprobable.
      public static int rouleLeDe() {
        Random random = new Random();
        return random.nextInt(6) + 1;
       }
}

