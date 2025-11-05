package tableaux;

import java.util.Scanner;
import java.util.Stack;

public class EX4 {

	static int maxRectangle(int[][] m) {
		int n = m.length, p = m[0].length, maxAire = 0;
		int[] hauteur = new int[p];
		for (int i = 0; i < n; i++) {
			for (int j = 0; j < p; j++)
				hauteur[j] = m[i][j] == 0 ? 0 : hauteur[j] + 1;
			maxAire = Math.max(maxAire, maxHistogramme(hauteur));
		}
		return maxAire;
	}

	static int maxHistogramme(int[] h) {
		Stack<Integer> st = new Stack<>();
		int max = 0, i = 0;
		while (i < h.length) {
			if (st.isEmpty() || h[st.peek()] <= h[i])
				st.push(i++);
			else {
				int top = st.pop();
				int aire = h[top] * (st.isEmpty() ? i : i - st.peek() - 1);
				max = Math.max(max, aire);
			}
		}
		while (!st.isEmpty()) {
			int top = st.pop();
			int aire = h[top] * (st.isEmpty() ? i : i - st.peek() - 1);
			max = Math.max(max, aire);
		}
		return max;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt(), p = sc.nextInt();
		int[][] m = new int[n][p];
		for (int i = 0; i < n; i++)
			for (int j = 0; j < p; j++)
				m[i][j] = sc.nextInt();
		sc.close();
		System.out.println(maxRectangle(m));
	}
}
