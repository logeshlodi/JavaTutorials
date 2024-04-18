package arrayConcepts;

import java.util.Arrays;
import java.util.Scanner;

public class Array_Manipulation_Hackerrank {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		String numbers = scan.nextLine();
		int arrSize = Integer.parseInt(numbers.split(" ")[0]);
		int queriesCount = Integer.parseInt(numbers.split(" ")[1]);
		
		int[] finalArray = new int[arrSize];
		Arrays.fill(finalArray, 0);
		
		int[][] queries = new int[queriesCount][3];
		
		for (int i = 0; i < queriesCount; i++) {
			String query = scan.nextLine();
			String[] queryArr = query.split(" ");
			for (int j = 0; j < queryArr.length; j++) {
				queries[i][j] = Integer.parseInt( queryArr[j] );
			}
		}
		scan.close();
		
		int[] resultArr = calculate(finalArray, queries);
		
		System.out.println(Arrays.toString(resultArr));
		
		for (int i = 0; i < resultArr.length; i++) {
			for (int j = i+1; j < resultArr.length; j++) {
				int temp = 0;
				if(resultArr[i] < resultArr[j]) {
					temp = resultArr[i];
					resultArr[i] = resultArr[j];
					resultArr[j] = temp;
				}
			}
		}
		
		System.out.println(resultArr[resultArr.length - 1]);
		
	}
	
	static int[] calculate(int[] finalArray, int[][] queries) {
		for( int[] arr : queries ) {			
			int start = arr[0] - 1, end = arr[1], value = arr[2];
			for (int i = start ; i < end; i++) {
				finalArray[i] = finalArray[i] + value;
			}
		}
		return finalArray;
	}
	
}
