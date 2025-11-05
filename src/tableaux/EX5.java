package tableaux;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class EX5 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		List<Integer> t = new ArrayList<>();
		while (sc.hasNextInt())
			t.add(sc.nextInt());
		sc.close();

		int n = t.size();
		boolean[] seen = new boolean[n + 1];
		for (int x : t) {
			if (x < 1 || x > n || seen[x]) {
				System.out.println("Non");
				return;
			}
			seen[x] = true;
		}

		int pos1 = t.indexOf(1);
		boolean valide = true;
		for (int i = 0; i < n; i++) {
			if (t.get((pos1 + i) % n) != i + 1) {
				valide = false;
				break;
			}
		}

		System.out.println(valide ? "Oui" : "Non");
	}

}
