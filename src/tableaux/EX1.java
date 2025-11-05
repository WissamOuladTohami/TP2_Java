package tableaux;

import java.util.*;

public class EX1 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		List<Integer> t = new ArrayList<>();

		while (sc.hasNextInt()) {
			t.add(sc.nextInt());
		}
		sc.close();

		int n = t.size();
		if (n == 0) {
			System.out.println(0);
			return;
		}

		int[] dp = new int[n];
		Arrays.fill(dp, 1);
		int maxLen = 1;

		for (int i = 1; i < n; i++) {
			for (int j = 0; j < i; j++) {
				if (t.get(j) < t.get(i)) {
					dp[i] = Math.max(dp[i], dp[j] + 1);
				}
			}
			maxLen = Math.max(maxLen, dp[i]);
		}

		System.out.println(maxLen);
	}

}
