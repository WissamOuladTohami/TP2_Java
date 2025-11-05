package tableaux;

import java.util.Scanner;

public class EX10 {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        int[][] m = new int[3][3];
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                m[i][j] = sc.nextInt();
        sc.close();

        int somme = m[0][0] + m[0][1] + m[0][2];
        boolean magique = true;

        for (int i = 0; i < 3; i++) {
            int ligne = 0, colonne = 0;
            for (int j = 0; j < 3; j++) {
                ligne += m[i][j];
                colonne += m[j][i];
            }
            if (ligne != somme || colonne != somme) {
                magique = false;
                break;
            }
        }

        int diag1 = m[0][0] + m[1][1] + m[2][2];
        int diag2 = m[0][2] + m[1][1] + m[2][0];
        if (diag1 != somme || diag2 != somme) magique = false;

        System.out.println(magique ? "Oui" : "Non");
    }

}
