package tableaux;

import java.util.Scanner;

public class EX9 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[][] m = new int[n][n];
		for (int i = 0; i < n; i++)
			for (int j = 0; j < n; j++)
				m[i][j] = sc.nextInt();
		sc.close();

		int diag1 = 0, diag2 = 0;
		for (int i = 0; i < n; i++) {
			diag1 += m[i][i];
			diag2 += m[i][n - 1 - i];
		}

		System.out.println(Math.abs(diag1 - diag2));
	}

}
