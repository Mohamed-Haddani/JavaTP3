package tp3package;

public class Ex4 {

    public static void main(String[] args) {
        // 1. Création de deux tableaux de test
        double[][] tableau1 = {
            {1.5, 2.0, 3.5},
            {4.0, 5.0, 6.0}
        };

        double[][] tableau2 = {
            {10.0, 10.0, 10.0},
            {20.0, 20.0, 20.0}
        };

        // 2. Tests des méthodes
        System.out.println("--- Affichage du Tableau 1 ---");
        affiche(tableau1);

        System.out.println("\nLe tableau 1 est-il régulier ? " + regulier(tableau1));

        System.out.println("\nSomme de chaque ligne du Tableau 1 :");
        double[] somLignes = sommeLignes(tableau1);
        for (int i = 0; i < somLignes.length; i++) {
            System.out.println("Ligne " + i + " : " + somLignes[i]);
        }

        System.out.println("\n--- Résultat de la somme (Tableau 1 + Tableau 2) ---");
        double[][] resultatSomme = somme(tableau1, tableau2);
        if (resultatSomme != null) {
            affiche(resultatSomme);
        } else {
            System.out.println("Erreur : Les tableaux ne sont pas compatibles.");
        }
    }

    // --- MÉTHODES STATIQUES ---

    // Affiche le contenu du tableau
    public static void affiche(double[][] t) {
        for (int i = 0; i < t.length; i++) {
            for (int j = 0; j < t[i].length; j++) {
                System.out.print(t[i][j] + "  ");
            }
            System.out.println(); // Saut de ligne
        }
    }

    // Vérifie si toutes les lignes ont la même longueur
    public static boolean regulier(double[][] t) {
        for (int i = 1; i < t.length; i++) {
            if (t[i].length != t[0].length) {
                return false;
            }
        }
        return true;
    }

    // Calcule la somme pour chaque ligne et renvoie un tableau simple
    public static double[] sommeLignes(double[][] t) {
        double[] res = new double[t.length];
        for (int i = 0; i < t.length; i++) {
            for (int j = 0; j < t[i].length; j++) {
                res[i] += t[i][j];
            }
        }
        return res;
    }

    // Additionne deux tableaux case par case
    public static double[][] somme(double[][] t1, double[][] t2) {
        // On vérifie si les deux sont réguliers et de même taille
        if (!regulier(t1) || !regulier(t2)) return null;
        if (t1.length != t2.length || t1[0].length != t2[0].length) return null;

        double[][] res = new double[t1.length][t1[0].length];
        for (int i = 0; i < t1.length; i++) {
            for (int j = 0; j < t1[i].length; j++) {
                res[i][j] = t1[i][j] + t2[i][j];
            }
        }
        return res;
    }
}