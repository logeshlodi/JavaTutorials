package io.github.logeshlodi.javacore.lesson27_programs;

public class ShapePatternsExample {
	public static void main(String args[]) {

		//Pattern 1
		for (int a = 1; a <= 4; a++) {
			for (int b = 1; b <= 4; b++) {
				System.out.print("* ");
			}
			System.out.println("");
		}
		System.out.println("");

		//Pattern 2
		for (int c = 1; c <= 4; c++) {
			for (int d = 1; d <= c; d++) {
				System.out.print(d + " ");
			}
			System.out.println("");
		}
		System.out.println("");

		//Pattern 3
		for (int e = 1; e <= 5; e++) {
			if (e == 1 || e == 5)
				for (int f = 1; f <= 5; f++) {
					System.out.print("$ ");
				}
			else {
				System.out.print("$       $");
			}
			System.out.println("");
		}
		System.out.println("");

		//Pattern 4
		for (char ch = 65; ch <= 70; ch++) {
			for (char dh = 65; dh <= ch; dh++) {
				System.out.print(dh + " ");
			}
			System.out.println("");
		}
		System.out.println("");

		//Pattern 5
		for (int g = 1; g <= 4; g++) {
			for (int h = 4; h >= g; h--) {
				System.out.print("* ");
			}
			System.out.println("");
		}
		System.out.println("");

		//Pattern 6
		// Fixed: the old loop condition was i >= 4, so only one row was printed.
		for (int i = 4; i >= 1; i--) {
			for (int j = 4; j >= i; j--) {
				System.out.print("* ");
			}
			System.out.println("");
		}
		System.out.println("");

	}

}