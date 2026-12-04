import java.util.*;

public class HangmanManager {
	
	private Set<String> words;
	private int length;
	private int guessesLeft;
	private Set<Character> guesses;
	
	public HangmanManager(Collection<String> dictionary, int length, int max) {
		if (length < 1 || max < 0) {
			throw new IllegalArgumentException();
		}
		words = new TreeSet<>();
		for (String word: dictionary) {
			if (word.length() == length) {
				words.add(word);
			}
		}
		this.length = length;
		this.guessesLeft = max;
		this.guesses = new TreeSet<Character>();
	}
	
	public Set<String> words() {
		return words;
	}
	
	public int guessesLeft() {
		return guessesLeft;
	}
	
	public Set<Character> guesses() {
		return guesses;
	}
	
	public String pattern() {
		return "";
	}
	
	public int record(char guess) {
		return 0;
		// Throw exceptions
		
		// Initialize a map<String, ArrayList<String>> fpr patterns
		
		// For each word:
			// Create a pattern string for the word
			// Add it to the map or add to an existing one if there is one it already fits
		
		// Find out which pattern leaves the most words by iterating
		
		// 
		// Take one guess away if no char in word
		// Return amount of chars in that pattern
		
	}
	
}
