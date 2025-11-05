package tableaux;

import java.util.Scanner;

public class EX3 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		sc.close();

		int[][] m = new int[n][n];
		int val = 1;
		int haut = 0, bas = n - 1, gauche = 0, droite = n - 1;

		while (haut <= bas && gauche <= droite) {
			for (int j = gauche; j <= droite; j++)
				m[haut][j] = val++;
			haut++;
			for (int i = haut; i <= bas; i++)
				m[i][droite] = val++;
			droite--;
			if (haut <= bas) {
				for (int j = droite; j >= gauche; j--)
					m[bas][j] = val++;
				bas--;
			}
			if (gauche <= droite) {
				for (int i = bas; i >= haut; i--)
					m[i][gauche] = val++;
				gauche++;
			}
		}

		for (int i = 0; i < n; i++) {
			for (int j = 0; j < n; j++)
				System.out.print(m[i][j] + " ");
			System.out.println();
		}
	}

}
