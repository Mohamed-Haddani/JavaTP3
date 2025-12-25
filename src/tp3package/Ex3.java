package tp3package;

import java.util.Scanner;

public class Ex3 {
    public static void main(String[] args) {
        Scanner reader = new Scanner(System.in);
        
        System.out.print("Combien de valeurs : ");
        int n = reader.nextInt();
        
        // 1. Déclaration et création du tableau de taille n
        int[] carres = new int[n];
        
        // 2. Remplissage du tableau avec les carrés des n premiers impairs
        for (int i = 0; i < n; i++) {
            // Formule pour trouver le i-ème nombre impair : 2*i + 1
            int nombreImpair = 2 * i + 1;
            carres[i] = nombreImpair * nombreImpair;
        }
        
        // 3. Affichage des valeurs stockées dans le tableau
        for (int i = 0; i < n; i++) {
            int nombreImpair = 2 * i + 1;
            System.out.println(nombreImpair + " a pour carre " + carres[i]);
        }
        
        reader.close();
    }
}