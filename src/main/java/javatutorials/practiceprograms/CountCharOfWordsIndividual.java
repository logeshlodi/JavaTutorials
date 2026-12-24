package javatutorials.practiceprograms;

// Fixed in 2026: count() had no body and a misplaced brace nested the public class inside CountCharacters,
// so "java CountCharOfWordsIndividual" could not find the class. It now prints the length of each word.
class CountCharacters
{
	static void count(String str) {
		for (String word : str.trim().split("\\s+")) {
			System.out.println(word + " has " + word.length() + " characters");
		}
	}
}

public class CountCharOfWordsIndividual {

	public static void main(String[] args) {
		String str="hello world";
		CountCharacters.count(str);
	}
}
