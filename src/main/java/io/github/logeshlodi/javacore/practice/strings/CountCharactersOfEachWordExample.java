package io.github.logeshlodi.javacore.practice.strings;

// Fixed in 2026: count() had no body and a misplaced brace nested the public class inside CountCharacters,
// so "java CountCharactersOfEachWordExample" could not find the class. It now prints the length of each word.
class CountCharacters
{
	static void count(String text) {
		for (String word : text.trim().split("\\s+")) {
			System.out.println(word + " has " + word.length() + " characters");
		}
	}
}

public class CountCharactersOfEachWordExample {

	public static void main(String[] args) {
		String text="hello world";
		CountCharacters.count(text);
	}
}
