package tableaux;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class EX8 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		List<Integer> liste = new ArrayList<>();
		while (sc.hasNextInt())
			liste.add(sc.nextInt());
		sc.close();

		int n = liste.size();
		boolean[] present = new boolean[n + 1];
		for (int x : liste)
			if (x >= 1 && x <= n)
				present[x] = true;

		List<Integer> manquants = new ArrayList<>();
		for (int i = 1; i <= n; i++)
			if (!present[i])
				manquants.add(i);

		for (int i = 0; i < manquants.size(); i++) {
			System.out.print(manquants.get(i));
			if (i < manquants.size() - 1)
				System.out.print(" ");
		}
		System.out.println();
	}

}
