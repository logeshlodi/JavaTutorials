package interviewQuestions;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;

public class Gainsight_InterviewQuestion {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		System.out.println("test");
		String[] array = { "10:20:55", "10:20:55", "10:20:55" };
		String[] input = {"10:20:55","3","10:20:55","10:20:57","10:21:55"};
		//BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		String line;
		/*
		 * int count = 0; while ((line = br.readLine()) != nul,3l) { input[count] = line;
		 * count++; } br.close();
		 */
		String[] cons = input[0].split(":");
		LocalTime from = LocalTime.of(Integer.parseInt(cons[0]), Integer.parseInt(cons[1]), Integer.parseInt(cons[2]));
		for (int i = 2; i <= Integer.parseInt(input[1]) + 1; i++) {
			String[] splitStr = input[i].split(":");
			LocalTime to = LocalTime.of(Integer.parseInt(splitStr[0]), Integer.parseInt(splitStr[1]),
					Integer.parseInt(splitStr[2]));
			long seconds = ChronoUnit.SECONDS.between(from, to);
			System.out.println(seconds);
			if (seconds == 0)
				System.out.println("now");
			else if (seconds < 60 && seconds > 0)
				System.out.println(seconds + " sec ago");
			else if (seconds >= 60 && seconds < 3600)
				System.out.println(seconds / 60 + " min ago");
			else if (seconds >= 3600 && seconds < 86400)
				System.out.println(seconds / 3600 + " hour ago");
			else
				System.out.println("Invalid input");
		}

	}

}
