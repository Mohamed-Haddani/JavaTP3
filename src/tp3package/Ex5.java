package tp3package;

import java.util.Scanner;

public class Ex5 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1. Lecture de N
        System.out.print("Entrez N : ");
        int n = sc.nextInt();
        int[][] A = new int[n][n];

        // 2. Lecture de la matrice
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                A[i][j] = sc.nextInt();
            }
        }

        // 3. Rotation 90° horaire
        rotate90ClockwiseInPlace(A);

        // 4. Affichage du résultat
        System.out.println("\nSortie (90° horaire) :");
        afficherMatrice(A);

        sc.close();
    }

    public static void rotate90ClockwiseInPlace(int[][] A) {
        int n = A.length;

        // Étape 1 : Transposition (A[i][j] <-> A[j][i])
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) { // j commence à i+1 pour ne pas échanger deux fois
                int temp = A[i][j];
                A[i][j] = A[j][i];
                A[j][i] = temp;
            }
        }

        // Étape 2 : Inversion de chaque ligne
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n / 2; j++) {
                int temp = A[i][j];
                A[i][j] = A[i][n - 1 - j];
                A[i][n - 1 - j] = temp;
            }
        }
    }

    // Bonus : 180° (Inverser les lignes, puis inverser les colonnes)
    public static void rotate180InPlace(int[][] A) {
        int n = A.length;
        // Inverser les lignes
        for (int i = 0; i < n / 2; i++) {
            int[] temp = A[i];
            A[i] = A[n - 1 - i];
            A[n - 1 - i] = temp;
        }
        // Inverser les éléments dans chaque ligne
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n / 2; j++) {
                int temp = A[i][j];
                A[i][j] = A[i][n - 1 - j];
                A[i][n - 1 - j] = temp;
            }
        }
    }

    public static void afficherMatrice(int[][] A) {
        for (int[] ligne : A) {
            for (int val : ligne) {
                System.out.print(val + " ");
            }
            System.out.println();
        }
    }
}
