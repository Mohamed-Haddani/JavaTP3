package tp3package;

import java.util.Scanner;

public class Ex6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final int MAXV = 100000;

        System.out.println("=== Calcul des Valeurs Distinctes (Fenêtre Glissante) ===");

        // 1. Saisie des paramètres principaux
        System.out.print("Entrez la taille du tableau (n) : ");
        int n = sc.nextInt();

        System.out.print("Entrez la taille de la fenêtre (k) : ");
        int k = sc.nextInt();

        // Vérification de sécurité pour k
        if (k > n || k <= 0) {
            System.out.println("Erreur : k doit être compris entre 1 et n.");
            return;
        }

        // 2. Remplissage du tableau
        int[] T = new int[n];
        System.out.println("Veuillez saisir les " + n + " entiers du tableau (compris entre 0 et " + MAXV + ") :");
        for (int i = 0; i < n; i++) {
            System.out.print("Élément " + (i + 1) + " : ");
            T[i] = sc.nextInt();
        }

        // 3. Initialisation des outils de calcul
        int[] freq = new int[MAXV + 1];
        int distinctCount = 0;
        StringBuilder resultat = new StringBuilder();

        System.out.println("\n--- Analyse en cours ---");

        // 4. Traitement de la première fenêtre [0..k-1]
        for (int i = 0; i < k; i++) {
            int val = T[i];
            if (freq[val] == 0) {
                distinctCount++;
            }
            freq[val]++;
        }
        resultat.append(distinctCount).append(" ");

        // 5. Glissement de la fenêtre
        for (int i = k; i < n; i++) {
            // Élément qui sort de la fenêtre (à gauche)
            int out = T[i - k];
            freq[out]--;
            if (freq[out] == 0) {
                distinctCount--;
            }

            // Élément qui entre dans la fenêtre (à droite)
            int in = T[i];
            if (freq[in] == 0) {
                distinctCount++;
            }
            freq[in]++;

            resultat.append(distinctCount).append(" ");
        }

        // 6. Affichage du résultat final
        System.out.println("Nombre de valeurs distinctes par fenêtre :");
        System.out.println(resultat.toString().trim());
        
        System.out.println("\n=== Fin du programme ===");
        sc.close();
    }
}