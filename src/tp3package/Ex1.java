package tp3package;

import java.util.Scanner;

public class Ex1 {
	   public static void main(String[] args) {
	        // Création d'un objet Scanner pour lire l'entrée utilisateur
	        Scanner reader = new Scanner(System.in);
	        
	        System.out.print("Entrez le nombre de termes (n) : ");
	        int n = reader.nextInt();
	        
	        double somme = 0.0;

	        // Boucle pour calculer la somme
	        for (int i = 1; i <= n; i++) {
	            // Note : 1.0 (double) force la division à être décimale
	            somme += 1.0 / i;
	        }

	        // Affichage du résultat
	        System.out.println("La somme des " + n + " premiers termes est : " + somme);
	        
	        reader.close();
	    }

}
