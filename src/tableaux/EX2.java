package tableaux;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class EX2 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		List<Integer> t = new ArrayList<>();
		while (sc.hasNextInt())
			t.add(sc.nextInt());
		sc.close();

		int n = t.size();
		if (n == 0)
			return;

		int[] maxGauche = new int[n];
		int[] minDroite = new int[n];

		maxGauche[0] = t.get(0);
		for (int i = 1; i < n; i++)
			maxGauche[i] = Math.max(maxGauche[i - 1], t.get(i));

		minDroite[n - 1] = t.get(n - 1);
		for (int i = n - 2; i >= 0; i--)
			minDroite[i] = Math.min(minDroite[i + 1], t.get(i));

		List<Integer> pivots = new ArrayList<>();
		for (int i = 0; i < n; i++) {
			boolean gaucheOK = (i == 0) || maxGauche[i - 1] <= t.get(i);
			boolean droiteOK = (i == n - 1) || minDroite[i + 1] >= t.get(i);
			if (gaucheOK && droiteOK)
				pivots.add(t.get(i));
		}

		if (pivots.isEmpty())
			System.out.println("Aucun pivot");
		else
			System.out.println("Pivots : " + pivots.toString().replaceAll("[\\[\\]]", ""));
	}
}
