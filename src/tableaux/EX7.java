package tableaux;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class EX7 {

	public static int trouverMajoritaire(int[] t) {
		int candidat = -1, compteur = 0;
		for (int x : t) {
			if (compteur == 0) {
				candidat = x;
				compteur = 1;
			} else if (x == candidat) {
				compteur++;
			} else {
				compteur--;
			}
		}
		compteur = 0;
		for (int x : t)
			if (x == candidat)
				compteur++;
		return compteur > t.length / 2 ? candidat : -1;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		List<Integer> liste = new ArrayList<>();
		while (sc.hasNextInt())
			liste.add(sc.nextInt());
		sc.close();
		int[] t = liste.stream().mapToInt(i -> i).toArray();
		System.out.println(trouverMajoritaire(t));
	}

}
