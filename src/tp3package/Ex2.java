package tp3package;

import java.util.Scanner;

public class Ex2 {
    public static void main(String[] args) {
        Scanner reader = new Scanner(System.in);
        
        System.out.print("Entrez la hauteur du triangle : ");
        int hauteur = reader.nextInt();
        
        // Boucle pour chaque ligne
        for (int i = 1; i <= hauteur; i++) {
            
            // Calcul du nombre d'étoiles pour la ligne actuelle
            int nbEtoiles = 2 * i - 1;
            
            // Boucle pour afficher les étoiles
            for (int j = 0; j < nbEtoiles; j++) {
                System.out.print("*");
            }
            
            // Passage à la ligne suivante
            System.out.println();
        }
        
        reader.close();
    }
}
