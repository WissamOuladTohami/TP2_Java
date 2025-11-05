package tableaux;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class EX6 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		List<Integer> t = new ArrayList<>();
		while (sc.hasNextInt())
			t.add(sc.nextInt());
		sc.close();

		int maxCourant = t.get(0), maxGlobal = t.get(0);
		for (int i = 1; i < t.size(); i++) {
			maxCourant = Math.max(t.get(i), maxCourant + t.get(i));
			maxGlobal = Math.max(maxGlobal, maxCourant);
		}

		System.out.println(maxGlobal);
	}

}
